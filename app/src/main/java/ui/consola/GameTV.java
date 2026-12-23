package ui.consola;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.Hallway;
import domain.graph.IRoom;
import domain.graph.Maze;
import engine.PlayerQueue;

import java.util.Iterator;

/**
 * UI Presentation Layer - handles all menu printing and user output.
 * Separates display logic from business logic.
 */
public class GameTV implements IGameUI {

    public void printMessage(String message) {
        System.out.println(message);
    }

    public void printMainMenu() {
        System.out.println("\n===============================");
        System.out.println("      MAZE");
        System.out.println("===============================\n");

        System.out.println("1) LOBBY");
        System.out.println("2) WORKSHOP");
        System.out.println("0) QUIT\n");
    }

    public void printGameModeMenu() {
        System.out.println("\n===============================");
        System.out.println("        LOBBY");
        System.out.println("===============================\n");

        System.out.println("1) Simulation Royale (Bots)");
        System.out.println("2) Play with Solo/Friends\n");
    }

    public void printMapManagerMenu() {
        System.out.println("\n===============================");
        System.out.println("        WORKSHOP");
        System.out.println("===============================\n");

        System.out.println("1) Load your favourite MAZE");
        System.out.println("2) Create / Edit Graph");
        System.out.println("3) Maze Details!");
        System.out.println("4) Shortest PATH (CHEAT CODE)");
        System.out.println("0) BACK\n");
    }

    public void printEditorMenu() {
        System.out.println("1) Watch your MAZE");
        System.out.println("2) Add Room");
        System.out.println("3) Remove Room");
        System.out.println("4) Add Hallway");
        System.out.println("5) Remove Hallway");
        System.out.println("0) Save & Back\n");
    }

    public void printWholeGraph(Maze maze) throws EmptyCollectionException {

        Iterator<IRoom> iterator = maze.getAllRoom();
        while (iterator.hasNext()) {
            IRoom room = iterator.next();

            System.out.println(room);
        }

        Iterator<Hallway> hallwayIterator = maze.getHallwayList();
        while (hallwayIterator.hasNext()) {
            Hallway hallway = hallwayIterator.next();

            System.out.println(hallway);
        }
    }

    public void printShortestPath(Maze maze, IRoom start, IRoom end) throws EmptyCollectionException {

        System.out.println("===== SHORTEST PATH =====");

        Iterator<IRoom> iterator = maze.shortestPath(start, end);

        if (!iterator.hasNext()) {
            System.out.println("No path found.");
            System.out.println("=========================\n");
            return;
        }

        while (iterator.hasNext()) {
            IRoom room = iterator.next();
            System.out.println(" -> " + room.getId() + " [" + room.getType().toString() + "]");
        }

        System.out.println("=========================");
    }

    @Override
    public void updateVisuals(Maze maze, PlayerQueue players, Player currentPlayer) {

    }

    public void updateVisuals(Maze maze, Iterator<domain.character.Player> players, domain.character.Player currentPlayer) {
        // No graphical update for console TV
    }
}
