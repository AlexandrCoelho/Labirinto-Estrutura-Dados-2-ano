package launcher.workshop;

import customexceptions.EmptyCollectionException;
import domain.graph.IRoom;
import dataio.importer.IDataHuman;
import domain.graph.Maze;
import org.json.simple.JSONObject;
import dataio.exporter.IExporter;
import ui.consola.IGameUI; // Added

import java.io.File;
import java.util.Iterator;

/**
 * The controller responsible for managing map operations.
 */
public class MapManager {

    private final IExporter<JSONObject> exporter;

    private final IDataHuman input;

    private final IGameUI gameTV;
    private final MapLoader loader;

    /**
     * Constructs a new MapManager with the necessary dependencies.
     *
     * @param input The handler for user input.
     * @param gameTV The UI handler for displaying menus and graph information.
     * @param loader The service responsible for parsing existing map files.
     * @param exporter The service responsible for saving JSON data to disk.
     */
    public MapManager(IDataHuman input, IGameUI gameTV, MapLoader loader, IExporter<JSONObject> exporter) {
        this.input = input;
        this.gameTV = gameTV;
        this.loader = loader;
        this.exporter = exporter;
    }

    /**
     * Opens the main map management menu.
     *
     * @return The selected or created {@link Maze} instance to be used by the launcher, or null if the user chooses to exit.
     * @throws EmptyCollectionException If fail due to empty data structures.
     */
    public Maze openMenu() throws EmptyCollectionException {

        String[] options = {"1. Load Maze", "2. Create/Edit Maze", "3. View Structure", "4. Cheat Path", "0. Back"};

        while (true) {
            // this.gameTV.printMapManagerMenu(); // Visual menu replaces this

            String optionStr = input.getIdArray("Workshop Menu", options);
            if (optionStr == null) return null;
            
            // Extract "1" from "1. Load Maze"
            String option = optionStr.substring(0, 1);

            switch (option) {

                case "1":
                    return this.loader.loadMaze();

                case "2":
                    return this.openEditor();

                case "3":
                    Maze mazeLoaded = loader.loadMaze();
                    this.gameTV.printWholeGraph(mazeLoaded);
                    break;

                case "4":
                    Maze cheatCode = loader.loadMaze();

                    Iterator<IRoom> entrances = cheatCode.getEntrances();
                    this.gameTV.printShortestPath(cheatCode, entrances.next(), cheatCode.getTreasure());

                    break;


                case "0":
                    return null;

                default:
                    this.gameTV.printMessage("Not a valid Option!.");
            }
        }
    }

    /**
     * Handles the map creation and editing workflow.
     *
     * @return The modified {@link Maze} if valid and saved, or null if the map was invalid or the user canceled.
     * @throws EmptyCollectionException If fail due to empty data structures.
     */
    private Maze openEditor() throws EmptyCollectionException {

        this.gameTV.printMessage("1 <-> Create New Map");
        this.gameTV.printMessage("2 <-> Edit Existing Map");

        String option = input.getString("Choose: ");
        Maze maze;

        if ("2".equals(option)) {
            maze = loader.loadMaze();
            if (maze == null) {
                return null;
            }

        } else {
            maze = new Maze();
        }

        if (gameTV instanceof ui.swing.SwingGameUI) {
             ui.swing.GameWindow win = ((ui.swing.SwingGameUI) gameTV).getWindow();
             VisualMapEditor visualEditor = new VisualMapEditor(input, maze, win);
             visualEditor.openEditor();
             // Ensure we switch back to Menu/Game view on exit
             // win.showMenu(...); // Actually MapManager loop continues and shows menu
        } else {
             // Fallback for console
             MapEditor editor = new MapEditor(input, maze, gameTV);
             editor.openEditor();
        }

        if (!maze.isValid()) {
            gameTV.printMessage("Invalid MAP, try a NEW ONE!.");
            return null;
        }

        String fileName = input.getString("Name your new map!: ");

        JSONObject json = new MapBuilder(maze).build();
        
        String mapsDir = "jsonFiles/maps/";
        if (!new File(mapsDir).exists()) {
            mapsDir = "app/jsonFiles/maps/";
        }
        
        exporter.export(json, mapsDir + fileName + ".json");

        this.gameTV.printMessage("Map successfuly saved, Have Fun!");

        return maze;
    }
}