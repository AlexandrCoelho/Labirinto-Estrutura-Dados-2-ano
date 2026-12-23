package launcher;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.enigma.EnigmaManager;
import engine.GameEngine;
import engine.IGameEngine;
import engine.PlayerQueue;
import dataio.importer.IDataHuman;
import reports.GameReportGenerator;
import domain.graph.Maze;
import org.json.simple.JSONObject;
import dataio.exporter.IExporter;
import ui.consola.IGameTracker; // Added
import ui.consola.IGameUI;      // Added

import java.io.File;

/**
 * Class responsible for launching and managing the game session.
 */
public class GameLauncher {

    private final IDataHuman humanImporter;
    private final Maze maze;

    private final IGameUI gameTV;
    private final IGameTracker gameTracker;

    private final EnigmaManager enigmas;
    private final PlayerSetup playerSetup;

    private final IExporter<JSONObject> exporter;

    /**
     * Constructs a new GameLauncher for a specific map.
     *
     * @param maze          The {@link Maze} on which the game will be played.
     * @param humanImporter The input handler for player names and report interaction.
     * @param enigmas       The manager containing the riddles/challenges for the game.
     * @param gameTV        The UI handler for game output.
     * @param gameTracker   The service for tracking game statistics and metrics.
     * @param exporter      The service for exporting the final game report.
     */
    public GameLauncher(Maze maze, IDataHuman humanImporter, EnigmaManager enigmas, IGameUI gameTV, IGameTracker gameTracker, IExporter<JSONObject> exporter) {
        this.maze = maze;
        this.humanImporter = humanImporter;
        this.enigmas = enigmas;
        this.gameTV = gameTV;
        this.gameTracker = gameTracker;
        this.exporter = exporter;

        this.playerSetup = new PlayerSetup(humanImporter, gameTV);
    }

    /**
     * Starts the game session.
     *
     * @param gameMode selected game mode (provided by caller)
     * @throws EmptyCollectionException If critical collections are empty during execution.
     */
    public void start(int gameMode) throws EmptyCollectionException {
        this.enigmas.resetAndShuffle();
        this.gameTracker.onGameStart();

        PlayerQueue queue = this.playerSetup.createPlayers(gameMode, this.maze);

        IGameEngine engine = new GameEngine(maze, queue, enigmas, gameTracker, gameTV);
        engine.start();

        Player winner = engine.getWinner();

        this.gameTracker.printPathHistory(winner.getPathHistory());

        this.exportGameReport(winner);
    }

    public void start(PlayerQueue queue) throws EmptyCollectionException {
        this.enigmas.resetAndShuffle();
        this.gameTracker.onGameStart();

        IGameEngine engine = new GameEngine(maze, queue, enigmas, gameTracker, gameTV);
        engine.start();

        Player winner = engine.getWinner();

        this.gameTracker.printPathHistory(winner.getPathHistory());

        this.exportGameReport(winner);
    }

    /**
     * Generates and saves a JSON report of the completed game.
     *
     * @param winner The {@link Player} who won the game, whose data will be highlighted in the report.
     */
    private void exportGameReport(Player winner) {
        GameReportGenerator generator = new GameReportGenerator(exporter, winner);

        String reportName = this.humanImporter.getString("Report Title: ");

        String reportsDir = "reports/";
        if (!new File(reportsDir).exists()) {
            reportsDir = "app/reports/";
        }

        String reportPath = reportsDir + reportName + ".json";

        generator.export(reportPath);
        this.gameTV.printMessage("Report saved to: " + reportPath);
    }

}