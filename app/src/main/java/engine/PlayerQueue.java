package engine;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;
import utilitiesImpl.adt.QueueADT;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;
import utilitiesImpl.queues.CircularArrayQueue;

import java.util.Iterator;
import java.util.Random;

/**
 * Manages the turn-based system and the roster of active players in the game.
 */
public class PlayerQueue {

    /** Queue representing the standard turn rotation. */
    private final QueueADT<Player> mainTurn;

    /** Priority queue for players with extra turns. */
    private final QueueADT<Player> extraTurn;

    /** List containing all players for random access and iteration. */
    private final UnorderedListADT<Player> playersList;

    /** Random number generator for shuffling and random selection. */
    private final Random random = new Random();

    /**
     * Constructs a new PlayerQueue.
     * Initializes the turn queues and the player storage list.
     */
    public PlayerQueue() {
        this.mainTurn = new CircularArrayQueue<>();
        this.extraTurn = new CircularArrayQueue<>();
        this.playersList = new ArrayUnorderedList<>();
    }

    /**
     * Registers a new player into the game system.
     * The player is added to the main turn queue and the general player list.
     *
     * @param player The {@link Player} instance to add. If null, the operation is ignored.
     */
    public void addPlayer(Player player) {
        if (player == null) {
            return;
        }

        this.mainTurn.enqueue(player);
        this.playersList.addToRear(player);
    }

    public Player getFirstPlayer() throws EmptyCollectionException {
        return mainTurn.first();
    }

    /**
     * Ends the turn of the current player and requeues them for the next round.
     *
     * @throws EmptyCollectionException If the queues are empty when attempting to dequeue.
     */
    public void endTurn() throws EmptyCollectionException {
        Player player = this.dequeueCurrent();

        if (player.getExtraTurns() > 0) {
            player.consumeExtraTurn();
            this.extraTurn.enqueue(player);

        } else {
            this.mainTurn.enqueue(player);
        }
    }

    /**
     * Returns the total number of players currently in the game.
     *
     * @return The size of the player list.
     */
    public int size() {
        return playersList.size();
    }

    /**
     * Retrieves the player whose turn it is currently, without removing them from the queue.
     *
     * @return The {@link Player} currently taking their turn.
     * @throws EmptyCollectionException If both queues are empty.
     */
    public Player currentPlayer() throws EmptyCollectionException {
        if (!this.extraTurn.isEmpty()) {
            return this.extraTurn.first();
        }

        return mainTurn.first();
    }

    /**
     * Removes and returns the current player from the appropriate queue.
     * Helper method used to process turn transitions.
     *
     * @return The {@link Player} removed from the front of the queue.
     * @throws EmptyCollectionException If the queues are empty.
     */
    private Player dequeueCurrent() throws EmptyCollectionException {
        if (!this.extraTurn.isEmpty()) {
            return this.extraTurn.dequeue();
        }

        return mainTurn.dequeue();
    }

    /**
     * Selects a random player from the game, excluding the specified player.
     *
     * @param player The player initiating the action.
     * @return A random {@link Player} distinct from the argument, or null if no other players exist.
     */
    public Player playerRandomSwap(Player player) {

        if (player == null) {
            return null;
        }

        Player chosen = null;
        int count = 0;

        Iterator<Player> iterator = playersList.iterator();

        while (iterator.hasNext()) {
            Player tmpPlayer = iterator.next();

            if (!tmpPlayer.equals(player)) {
                count++;

                if (random.nextInt(count) == 0) {
                    chosen = tmpPlayer;
                }
            }
        }

        return chosen;
    }

    /**
     * Randomly shuffles the positions (Rooms) of all players in the game.
     * <p>
     * This method collects the current room of every player, shuffles the rooms
     * using the Fisher-Yates algorithm, and then reassigns the rooms to the players.
     * players swap locations with each other randomly.
     * </p>
     */
    public void shufflePositions() {

        int size = playersList.size();
        IRoom[] rooms = new IRoom[size];

        Iterator<Player> iterator = playersList.iterator();

        int index = 0;
        while (iterator.hasNext()) {
            Player player = iterator.next();

            rooms[index++] = player.getCurrentRoom();
        }

        for (int j = size - 1; j > 0; j--) {
            int k = random.nextInt(j + 1);
            IRoom tmp = rooms[j];

            rooms[j] = rooms[k];
            rooms[k] = tmp;
        }

        iterator = playersList.iterator();
        index = 0;
        while (iterator.hasNext()) {
            Player player = iterator.next();

            player.forcePosition(rooms[index++]);
        }
    }

    public boolean isEmpty(){
        return mainTurn.isEmpty();
    }
    /**
     * Returns an iterator to traverse all players registered in the game.
     *
     * @return An {@link Iterator} over the {@link Player} objects.
     */
    public Iterator<Player> getAllPlayers() {
        return this.playersList.iterator();
    }
}