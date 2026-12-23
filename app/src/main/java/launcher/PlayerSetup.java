package launcher;

import domain.character.Player;
import domain.character.PlayerFactory;
import domain.graph.IRoom;
import engine.PlayerQueue;
import domain.graph.Maze;
import dataio.importer.IDataHuman;
import ui.consola.IGameUI;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import java.util.Iterator;
import java.util.Random;

/**
 * Class responsible for initializing the participants of the game.
 */
public class PlayerSetup {

    private final PlayerFactory factory;
    private final IDataHuman humanImporter;
    private IGameUI gameUI;

    public PlayerSetup(IDataHuman humanImporter, IGameUI gameUI) {
        this.humanImporter = humanImporter;
        this.gameUI = gameUI;
        this.factory = new PlayerFactory();
    }

    /**
     * Creates players based on game mode.
     *
     * @param mode The game mode
     * @param maze The current Maze being played.
     * @return A PlayerQueue with the created players.
     */
    public PlayerQueue createPlayers(int mode, Maze maze) {
        PlayerQueue queue = new PlayerQueue();

        if (mode == 1) {
            IRoom entrance = this.getRandomEntrance(maze.getEntrances());
            int quantity = this.humanImporter.getNumber("How Many mini Robots?");

            for (int i = 0; i < quantity; i++) {
                String name = humanImporter.getString("Name your BOT: ");
                queue.addPlayer(factory.createBot(name, entrance));

                if (gameUI != null) {
                    try {
                        gameUI.updateVisuals(maze, queue, queue.currentPlayer());
                    } catch (Exception e) {
                    }
                }
            }


        } else if (mode == 2) {

            boolean tmp = true;
            while (tmp) {
                String name = humanImporter.getString("Enter Human Player name (or 'start' to finish): ");

                if (name.equalsIgnoreCase("start")) {
                    if (queue.size() > 0) {
                        tmp = false;
                    } else {
                        continue;
                    }
                }

                IRoom entrance = this.getRandomEntrance(maze.getEntrances());

                if (!name.equalsIgnoreCase("start") && !name.isEmpty()) {
                    queue.addPlayer(factory.createHuman(name, entrance, humanImporter));

                    if (gameUI != null) {
                        try {
                            gameUI.updateVisuals(maze, queue, queue.currentPlayer());
                        } catch (Exception e) {
                        }
                    }
                }
            }
        }

        return queue;
    }


    /**
     * Selects a random entrance room from the provided iterator of entrances.
     *
     * @param entrances An iterator over the maze's entrance rooms.
     * @return A randomly selected {@link IRoom} to serve as a spawn point.
     * @throws IllegalStateException If the maze has no entrance rooms defined.
     */
    private IRoom getRandomEntrance(Iterator<IRoom> entrances) {
        UnorderedListADT<IRoom> entrancesRoom = new ArrayUnorderedList<>();
        Random random = new Random();

        while (entrances.hasNext()) {
            entrancesRoom.addToRear(entrances.next());
        }

        if (entrancesRoom.isEmpty()) {
            throw new IllegalStateException("No entrance rooms found in the maze.");
        }

        Iterator<IRoom> iterator = entrancesRoom.iterator();
        int index = random.nextInt(entrancesRoom.size());

        int tmp = 0;
        while (iterator.hasNext()) {
            IRoom room = iterator.next();

            if (tmp == index) {
                return room;
            }
            tmp++;
        }

        return null;
    }
}