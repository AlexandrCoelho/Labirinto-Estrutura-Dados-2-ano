// java
package launcher;

import customexceptions.EmptyCollectionException;
import domain.enigma.EnigmaManager;
import dataio.importer.IDataHuman;
import domain.graph.Room;
import domain.graph.RoomType;
import launcher.workshop.MapLoader;
import launcher.workshop.MapManager;
import domain.graph.Maze;
import org.json.simple.JSONObject;
import dataio.exporter.IExporter;
import dataio.parser.IParser;
import ui.consola.IGameTracker; // Added
import ui.consola.IGameUI;      // Added
import engine.PlayerQueue;
import domain.character.Player;

import java.util.Iterator;

/**
 * Main menu - entry point of the game.
 * Handles navigation between game lobby and workshop.
 */
public class MainMenu {

    private final IDataHuman human;
    private final IParser<Maze> mapParser;
    private final EnigmaManager enigmaManager;
    private final IGameUI gameTV;
    private final IGameTracker gameTracker;
    private final IExporter<JSONObject> exporter;

    private MapManager mapManager;
    private Maze loadedMap;
    private final PlayerSetup playerSetup;
    private PlayerQueue lobbyQueue;

    public MainMenu(IDataHuman human, IParser<Maze> mapParser, EnigmaManager enigmaManager, IGameUI gameTV, IGameTracker gameTracker, IExporter<JSONObject> exporter) {
        this.human = human;
        this.mapParser = mapParser;
        this.enigmaManager = enigmaManager;
        this.gameTV = gameTV;
        this.gameTracker = gameTracker;
        this.exporter = exporter;
        this.playerSetup = new PlayerSetup(human, gameTV);
        this.lobbyQueue = new PlayerQueue();
        this.mapManager = null;
        this.loadedMap = null;
    }

    /**
     * Main menu loop.
     */
    public void start() throws Exception {
        boolean running = true;

        while (running) {
            gameTV.printMainMenu();

            String[] mainOptions = {"1. Play Game", "2. Workshop", "3. AddPlayers", "0. Exit"};
            String option = human.getIdArray("Choose: ", mainOptions);

            if (option == null) continue;

            if (option.startsWith("1")) {
                this.playGameMenu();
            } else if (option.startsWith("2")) {
                this.workshop();
            } else if (option.startsWith("3")) {
                this.addPlayers();
            } else if (option.startsWith("0")) {
                gameTV.printMessage("See you later");
                running = false;
            }
        }
    }

    private void playGameMenu() throws EmptyCollectionException {
        // Auto-load default map if none is selected
        if (this.loadedMap == null) {
            gameTV.printMessage("No map selected. Loading default map (simples.json)...");
            MapLoader loader = new MapLoader(human, mapParser, gameTV);
            this.loadedMap = loader.loadDefaultMap("simples.json");

            if (this.loadedMap == null) {
                gameTV.printMessage("Failed to load default map! Please go to Workshop.");
                return;
            }
        }

        if (this.lobbyQueue.isEmpty()) {
            gameTV.printMessage("Add Players first");
            // Auto-redirect to Add Players?
            this.addPlayers();
            if (this.lobbyQueue.isEmpty()) return; // If still empty, abort
        }


        gameTV.printMessage("Players ready! Starting game...");
        GameLauncher launcher = new GameLauncher(loadedMap, human, enigmaManager, gameTV, gameTracker, exporter);
        launcher.start(lobbyQueue);
    }

    public void addPlayers() throws EmptyCollectionException {

        // Auto-load default map if none is selected
        if (this.loadedMap == null) {
            gameTV.printMessage("No map selected. Loading default map (simples.json)...");
            MapLoader loader = new MapLoader(human, mapParser, gameTV);
            this.loadedMap = loader.loadDefaultMap("simples.json");

            if (this.loadedMap == null) {
                gameTV.printMessage("Failed to load default map! Please go to Workshop.");
                return;
            }
        }

        gameTV.printGameModeMenu();

        String[] modes = {"1. Bot Mode", "2. Manual Mode", "0. Back"};
        String modeOpt = human.getIdArray("Select Mode: ", modes);

        if (modeOpt == null || modeOpt.startsWith("0")) {
            return;
        }
        int mode = modeOpt.startsWith("1") ? 1 : 2;

        this.lobbyQueue = playerSetup.createPlayers(mode, loadedMap);

        gameTV.updateVisuals(loadedMap, lobbyQueue, lobbyQueue.currentPlayer());
    }


    /**
     * Workshop menu - load and edit maps.
     */
    private void workshop() throws EmptyCollectionException {
        if (mapManager == null) {
            MapLoader loader = new MapLoader(human, mapParser, gameTV);
            mapManager = new MapManager(human, gameTV, loader, exporter);
        }

        this.loadedMap = mapManager.openMenu();
    }
}