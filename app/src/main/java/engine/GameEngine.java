package engine;

import customexceptions.EmptyCollectionException;
import domain.enigma.EnigmaManager;
import domain.character.Player;
import domain.events.EventType;
import domain.graph.Hallway;
import domain.graph.IRoom;
import domain.graph.Maze;
import domain.events.IEvent;

import domain.graph.resolutions.IRoomResolution;
import ui.consola.IGameTracker;
import ui.consola.IGameUI; // Add UI reference

import domain.graph.resolutions.ResolutionContext;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Represents logic of the game .
 */
public class GameEngine implements IGameEngine {
    private static final int MAX_TURNS = 20;
    private static final double EVENT_APPLY_PROBABILITY = 0.45;

    private final Maze maze;
    private final PlayerQueue queue;
    private final EnigmaManager enigmas;

    private final IGameTracker gameTracker;
    private final IGameUI gameUI; // Add UI reference
    private final IEventDispatcher eventDispatcher;

    private final AtomicBoolean finished; // Thread-safe flag
    private volatile Player winner;

    /**
     * Constructor to a game engine.
     *
     * @param maze        The maze where the game will take place.
     * @param queue       The {@link PlayerQueue } that manage the players' turns.
     * @param enigmas
     * @param gameTracker The interface for tracking game events.
     * @param gameUI      The UI to update visuals.
     */
    public GameEngine(Maze maze, PlayerQueue queue, EnigmaManager enigmas, IGameTracker gameTracker, IGameUI gameUI) {
        this.maze = maze;
        this.queue = queue;
        this.enigmas = enigmas;

        this.gameTracker = gameTracker;
        this.gameUI = gameUI; // Initialize

        this.eventDispatcher = new EventDispatcher(queue);

        this.finished = new AtomicBoolean(false);
        this.winner = null;

        this.configureMapResolutions();
    }

    private void configureMapResolutions() {
        Iterator<IRoom> iterator = maze.getAllRoom();

        ResolutionContext context = new ResolutionContext(this.enigmas, this.gameTracker);

        while (iterator.hasNext()) {
            IRoom room = iterator.next();
            IRoomResolution resolution = room.getResolution();

            if (resolution != null) {
                resolution.configure(context);
            }
        }
    }

    /**
     * Principal cicle of the game.
     *
     * @throws EmptyCollectionException If there is an error accessing collections.
     */
    public void start() throws EmptyCollectionException {
        // Initial Draw
        if (this.gameUI != null) {
            this.gameUI.updateVisuals(this.maze, queue, queue.getFirstPlayer());
        }

        Iterator<Player> players = queue.getAllPlayers();
        int playerCount = queue.size();
        Thread[] threads = new Thread[playerCount];
        int i = 0;

        while (players.hasNext()) {
            Player p = players.next();
            threads[i] = new Thread(() -> runPlayerLoop(p));
            threads[i].start();
            i++;
        }

        // Wait for all threads to finish
        for (Thread t : threads) {
            if (t != null) {
                try {
                    t.join();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        this.winner = this.getWinner();
    }

    private void runPlayerLoop(Player player) {
        int turns = 0;
        while (!finished.get() && turns < MAX_TURNS) {
            try {
                playTurn(player);
                turns++;
                Thread.sleep(1000); // Independent delay
            } catch (EmptyCollectionException | InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Method that palys the turn.
     *
     * @throws EmptyCollectionException If there is an error accessing collections.
     */
    private void playTurn(Player player) throws EmptyCollectionException {

        // Synchronize checking/setting finished state if critical
        if (finished.get()) return;

        IRoom current = player.getCurrentRoom();

        synchronized (gameTracker) {
            this.gameTracker.onTurnStart(player);
        }

        player.decrementBlockedTurns();

        if (!player.canMove()) {
            synchronized (gameTracker) {
                this.gameTracker.onPlayerBlocked(player);
            }
            player.logEvent("TURN_SKIPPED_BLOCKED");
            return;
        }

        if (!current.getResolution().canAdvance() && this.solveRoom(player, current)) {
            return;
        }

        if (finished.get()) {
            return;
        }

        Iterator<IRoom> neighbors = this.maze.getNeighbors(current);
        IRoom next = player.getNavigator().chooseNextRoom(player, neighbors);

        IRoom prev = current;
        player.getNavigator().move(player, next);

        synchronized (gameTracker) {
            this.gameTracker.onMove(player, prev, next);
        }
        player.logMove(prev, next);

        this.solveEvent(player, prev, next);

        if (finished.get()) {
            return;
        }

        IRoom finalRoom = player.getCurrentRoom();

        if (!finalRoom.getResolution().canAdvance()) {
            boolean blocked = this.solveRoom(player, finalRoom);

            if (blocked) {
                return;
            }
        }

        // Update UI Visuals (Synchronized)
        if (this.gameUI != null) {
            synchronized (gameUI) {
                this.gameUI.updateVisuals(this.maze, this.queue, player);
            }
        }
    }

    /**
     * Method that trys solving the room.
     *
     * @param player the player trying to solve the room.
     * @param room the room to be solved.
     * @throws EmptyCollectionException If there is an error accessing collections.
     */
    private boolean solveRoom(Player player, IRoom room) throws EmptyCollectionException {

        if (room.equals(this.maze.getTreasure())) {
            synchronized (this) {
                if (!finished.get()) {
                    this.winner = player;
                    this.finished.set(true);
                }
            }
            return false;
        }

        IRoomResolution resolution = room.getResolution();
        if (resolution != null) {
            return resolution.resolve(player);
        }

        return false;
    }

    /**
     * Method that trys solving the event.
     *
     * @param player the player trying to solve the room.
     * @param from the room that the player is now.
     * @param to the room the player whant to go.
     * @throws EmptyCollectionException If there is an error accessing collections.
     */
    private void solveEvent(Player player, IRoom from, IRoom to) throws EmptyCollectionException {

        Hallway hallway = this.maze.getHallway(from, to);
        if (hallway == null) {
            return;
        }
        IEvent event = hallway.getEvent();

        if (event == null || event.getType() == EventType.NONE) {
            return;
        }

        if (Math.random() > EVENT_APPLY_PROBABILITY) {
            synchronized (gameTracker) {
                this.gameTracker.onEventNoApplied(player);
            }
            player.logEvent(event.getType() + "NONE");

            return;
        }

        synchronized (gameTracker) {
            this.gameTracker.onEventApplied(player, event);
        }
        player.logEvent(event.getType().toString());

        // Assuming eventDispatcher is thread safe or synchronized internally
        // If not, we might need synchronization here. 
        // Events like swapping players (MultiEvent) are risky.
        synchronized (this) {
            this.eventDispatcher.executeEvent(event, player);
        }
    }

    /**
     * Method that gets the winner.
     *
     * @return The player who won the game.
     * @throws EmptyCollectionException If there is an error accessing collections.
     */
    public Player getWinner() throws EmptyCollectionException {

        if (this.winner != null) {
            return this.winner;
        }

        Player premature = this.getPrematureWinner();
        this.winner = premature;

        synchronized (gameTracker) {
            this.gameTracker.onTimeout(this.winner);
        }
        return premature;
    }

    /**
     * Method that gets the winner, with the criteria of being closest to the final.
     *
     * @return The player who won the game.
     * @throws EmptyCollectionException If there is an error accessing collections.
     */
    private Player getPrematureWinner() throws EmptyCollectionException {
        Player closestPlayer = null;

        int bestDistance = this.maze.size();
        Iterator<Player> iterator = this.queue.getAllPlayers();

        while (iterator.hasNext()) {
            Player tmpPlayer = iterator.next();

            int distance = this.measurePath(tmpPlayer.getCurrentRoom(), this.maze.getTreasure());

            if (distance < bestDistance) {
                bestDistance = distance;
                closestPlayer = tmpPlayer;
            }
        }

        return closestPlayer;
    }

    /**
     * Method that measure the path between two rooms.
     *
     * @return The number os steps.
     * @throws EmptyCollectionException If there is an error accessing collections.
     */
    private int measurePath(IRoom from, IRoom to) throws EmptyCollectionException {
        Iterator<IRoom> iterator = this.maze.shortestPath(from, to);

        //inclui origem && destino
        int steps = -1;
        while (iterator.hasNext()) {
            iterator.next();
            steps++;
        }

        return steps;
    }
}