package launcher;

import dataio.parser.strategies.EventParser;
import dataio.parser.strategies.HallwayParser;
import dataio.parser.strategies.IParserStrategies;
import dataio.parser.strategies.RoomParser;
import domain.enigma.EnigmaChallenge;
import domain.enigma.EnigmaManager;
import dataio.exporter.JsonExporter;
import dataio.importer.ImporterJson;
import dataio.importer.IDataHuman;
import domain.events.IEvent;
import domain.graph.Hallway;
import domain.graph.IRoom;
import domain.graph.RoomFactory;
import domain.graph.Maze;
import org.json.simple.JSONObject;
import dataio.parser.ParserEnigma;
import dataio.parser.ParserMap;
import dataio.importer.IDataFiles;
import dataio.exporter.IExporter;
import dataio.parser.IParser;
import ui.consola.IGameTracker;
import ui.consola.IGameUI;

import ui.swing.GameWindow;
import ui.swing.SwingDataHuman;
import ui.swing.SwingGameUI;
import ui.swing.SwingGameTracker; // Added

import java.io.File;
import java.util.Scanner;

/**
 * The class that is a  entry point for the application.
 * Initializes all necessary components and provides the main menu.
 */
public class Configuration {

    private final IDataHuman humanImporter;
    private final IDataFiles fileImporter;

    private final IGameUI gameTV;
    private final IGameTracker gameTracker;

    private final IParser<Maze> mapParser;
    private final IParser<EnigmaChallenge> enigmaParser;

    private final EnigmaManager enigmaManager;
    private final EnigmaLoader enigmaLoader;

    private final RoomFactory roomFactory;
    private final IParserStrategies<IEvent> eventStrategy;
    private final IParserStrategies<IRoom> roomStrategy;
    private final IParserStrategies<Hallway> hallwayStrategy;

    private final IExporter<JSONObject> exporter;
    
    private final GameWindow window; // Keep reference if needed

    /**
     * Constructs the Configuration object and initializes the entire application dependency.
     */
    public Configuration() {

        // Initialize Swing UI
        this.window = new GameWindow();
        this.gameTV = new SwingGameUI(this.window);
        this.gameTracker = new SwingGameTracker(this.window); // Use Swing Tracker

        this.fileImporter = new ImporterJson();
        
        // Use Swing Input
        this.humanImporter = new SwingDataHuman(this.window);

        this.enigmaManager = new EnigmaManager();
        this.roomFactory = new RoomFactory();

        this.eventStrategy = new EventParser();
        this.roomStrategy = new RoomParser(roomFactory);
        this.hallwayStrategy = new HallwayParser(eventStrategy);

        this.enigmaParser = new ParserEnigma();
        this.mapParser = new ParserMap(fileImporter, roomStrategy, eventStrategy, hallwayStrategy);

        this.enigmaLoader = new EnigmaLoader(fileImporter, enigmaParser);
        
        String enigmasPath = "jsonFiles/enigmas.json";
        if (!new File(enigmasPath).exists()) {
            enigmasPath = "app/jsonFiles/enigmas.json";
        }
        
        this.enigmaLoader.load(enigmasPath, enigmaManager);

        this.exporter = new JsonExporter();
    }

    /**
     * Creates and returns the main menu controller.
     *
     * @return A fully configured {@link MainMenu} instance ready to run.
     */
    public MainMenu mainMenu() {
        return new MainMenu(humanImporter, mapParser, enigmaManager, gameTV, gameTracker, exporter);
    }


}