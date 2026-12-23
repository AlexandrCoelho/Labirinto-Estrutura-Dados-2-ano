package launcher.workshop;

import customexceptions.EmptyCollectionException;
import dataio.importer.IDataHuman;
import domain.graph.Maze;
import dataio.parser.IParser;
import ui.consola.IGameUI; // Added

import java.io.File;

/**
 * Class responsible for loading {@link Maze} instances from the file system.
 */
public class MapLoader {

    private final String mapFolder;

    private final IDataHuman input;
    private final IParser<Maze> parser;
    private final IGameUI gameTV;

    /**
     * Constructs a new MapLoader.
     *
     * @param input The {@link IDataHuman} handler for user input.
     * @param parser The {@link IParser} strategy used to convert file data into a {@link Maze}.
     * @param gameTV The {@link IGameUI} handler for displaying file lists and messages.
     */
    public MapLoader(IDataHuman input, IParser<Maze> parser, IGameUI gameTV) {
        this.input = input;
        this.parser = parser;
        this.gameTV = gameTV;

        String path = "jsonFiles/maps";
        if (!new File(path).exists()) {
            path = "app/jsonFiles/maps";
        }
        this.mapFolder = path;
    }

    /**
     * Process of loading a maze.
     *
     * @return A valid {@link Maze} instance, or {@code null} if the user cancelled the selection,
     * no files were found, or the maze was invalid.
     * @throws EmptyCollectionException If an operation attempts to access an empty data structure
     */
    public Maze loadMaze() throws EmptyCollectionException {
        String filepath = chooseFile();

        if (filepath == null) {
            return null;
        }

        Maze maze = this.parser.parse(filepath);

        if (maze != null && maze.isValid()) {
            return maze;
        }

        return null;
    }

    /**
     * Method select a file from the map directory.
     *
     * @return The absolute path string of the selected file, or {@code null} if no file was selected
     * or the directory was empty.
     */
    private String chooseFile() {
        File folder = new File(this.mapFolder);
        File[] maps = folder.listFiles();

        if (maps == null || maps.length == 0) {
            this.gameTV.printMessage("No maps were found in " + this.mapFolder);
            return null;
        }

        File selectedFile = this.input.getIdArray("Maps to Choose:", maps);

        if (selectedFile == null) {
            return null;
        }

        return this.mapFolder + "/" + selectedFile.getName();
    }

    /**
     * Loads a default map (e.g., simples.json) without user interaction.
     * @param filename The name of the map file (e.g., "simples.json").
     * @return The loaded Maze or null if failed.
     */
    public Maze loadDefaultMap(String filename) {
        String filepath = this.mapFolder + "/" + filename;
        File file = new File(filepath);
        if (!file.exists()) {
            return null;
        }
        return this.parser.parse(filepath);
    }
}