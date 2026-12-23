package ui.swing;

import customexceptions.EmptyCollectionException;
import domain.graph.Hallway;
import domain.graph.IRoom;
import domain.graph.Maze;
import domain.character.Player;
import engine.PlayerQueue;
import ui.consola.IGameUI; // Added

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class SwingGameUI implements IGameUI {

    private final GameWindow window;

    public SwingGameUI(GameWindow window) {
        this.window = window;
    }

    public GameWindow getWindow() {
        return window;
    }

    @Override
    public void printGameModeMenu() {
        window.appendText("=== Game Modes ===");
        window.appendText("1. Bot Mode");
        window.appendText("2. Manual Mode");
    }

    @Override
    public void printMessage(String message) {
        window.appendText(message);
    }

    @Override
    public void printEditorMenu() {
        window.appendText("=== Map Editor ===");
        window.appendText("1. Create New Map");
        window.appendText("2. Edit Existing Map");
        window.appendText("0. Exit");
    }

    @Override
    public void printMainMenu() {
        window.appendText("\n=== Main Menu ===");
        window.appendText("1. Play Game");
        window.appendText("2. Workshop");
        window.appendText("3. Add Players");
        window.appendText("0. Exit");
    }

    @Override
    public void printMapManagerMenu() {
        window.appendText("\n=== Workshop ===");
        window.appendText("1. Load Maze");
        window.appendText("2. Open Editor");
        window.appendText("3. View Map Structure");
        window.appendText("4. Cheat: Find Shortest Path");
        window.appendText("0. Back");
    }

    @Override
    public void printWholeGraph(Maze maze) throws EmptyCollectionException {
        // Visually update the graph view
        window.getGraphPanel().updateState(maze, null);
        window.showGame();
        window.focusGraphView();

        window.appendText("\n--- Map Structure ---");
        // ... (remaining code)
    }

    @Override
    public void printShortestPath(Maze maze, IRoom start, IRoom end) throws EmptyCollectionException {
        window.appendText("===== SHORTEST PATH =====");

        Iterator<IRoom> iterator = maze.shortestPath(start, end);

        if (!iterator.hasNext()) {
            window.appendText("No path found.");
            window.appendText("=========================\n");
            return;
        }

        while (iterator.hasNext()) {
            IRoom room = iterator.next();
            window.appendText(" -> " + room.getId() + " [" + room.getType().toString() + "]");
        }

        window.appendText("=========================");
    }

    @Override
    public void updateVisuals(Maze maze, PlayerQueue players, Player currentPlayer) {

        // Ensure we are looking at the game
        window.showGame();

        // Update Graph View
        window.getGraphPanel().updateState(maze, players.getAllPlayers());

        // Update RPG View using the ACTUAL current player
        window.getRpgPanel().updateState(maze, currentPlayer, players.getAllPlayers());
    }
}