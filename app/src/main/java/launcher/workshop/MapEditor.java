package launcher.workshop;

import customexceptions.EmptyCollectionException;
import domain.events.IEvent;
import domain.graph.IRoom;
import dataio.importer.IDataHuman;
import domain.events.EventFactory;
import domain.graph.Hallway;
import domain.graph.Maze;
import domain.graph.Room;
import domain.graph.RoomType;
import domain.graph.resolutions.EnigmaResolution;
import domain.graph.resolutions.LeverResolution;
import domain.graph.resolutions.NormalResolution;
import ui.consola.IGameUI; // Added

import java.util.Iterator;

/**
 * A controller class that provides an interactive editor for the {@link Maze}.
 */
public class MapEditor {

    private final IDataHuman humanImporter;
    private final Maze maze;
    private final IGameUI gameTV;

    /**
     * Constructs a new MapEditor.
     *
     * @param human The {@link IDataHuman} implementation for reading user input.
     * @param maze The {@link Maze} instance to be edited.
     * @param gameTV The {@link IGameUI} implementation for displaying output.
     */
    public MapEditor(IDataHuman human, Maze maze, IGameUI gameTV) {
        this.humanImporter = human;
        this.maze = maze;
        this.gameTV = gameTV;
    }

    /**
     * Starts the interactive editor loop.
     *
     * @throws EmptyCollectionException If an operation attempts to access an empty data structure.
     */
    public void openEditor() throws EmptyCollectionException {

        while (true) {
            this.gameTV.printEditorMenu();
            String op = humanImporter.getString("Choose: ");

            switch (op) {
                case "1":
                    this.graphPrint();
                    break;

                case "2":
                    this.addRoom();
                    break;

                case "3":
                    this.removeRoom();
                    break;

                case "4":
                    this.addConnection();
                    break;

                case "5":
                    this.removeConnection();
                    break;

                case "0":
                    return;

                default:
                    this.gameTV.printMessage("Not a valid choice");
            }
        }
    }

    /**
     * Prints the current state of the graph.
     */
    private void graphPrint() throws EmptyCollectionException {
        Iterator<IRoom> iterator = this.maze.getAllRoom();

        while (iterator.hasNext()) {
            IRoom room = iterator.next();

            this.gameTV.printMessage(room.toString());
        }

        Iterator<Hallway> hallwayIterator = this.maze.getHallwayList();

        while (hallwayIterator.hasNext()) {
            Hallway tmpHallway = hallwayIterator.next();

            this.gameTV.printMessage(tmpHallway.toString());
        }
    }

    /**
     * Add a new room to the maze.
     * Instantiates the specific {@link Room} subclass based on the selected type.
     */
    private void addRoom() {
        String id = humanImporter.getString("ID: ").trim();

        if (id.isEmpty()) {
            this.gameTV.printMessage("ERROR: ID cannot be empty.");
            return;
        }

        if (this.maze.getRoom(id) != null) {
            this.gameTV.printMessage("ERROR: A room with ID '" + id + "' already exists!");
            return;
        }

        String name = humanImporter.getString("Name: ").trim();
        if (name.isEmpty()) {
            this.gameTV.printMessage("ERROR: Name cannot be empty.");
            return;
        }

        this.gameTV.printMessage("Valid Room types:");
        for (RoomType type : RoomType.values()) {
            this.gameTV.printMessage(" - " + type.name());
        }

        String typeInput = humanImporter.getString("Type: ").trim().toUpperCase();
        RoomType type;

        try {
            type = RoomType.valueOf(typeInput);
        } catch (Exception e) {
            this.gameTV.printMessage("Invalid type. Defaulting to NORMAL.");
            type = RoomType.NORMAL;
        }

        Room newRoom;

        switch (type) {
            case ENTRANCE:
                newRoom = new Room(id, RoomType.ENTRANCE, new NormalResolution());
                break;

            case ENIGMA:
                newRoom = new Room(id, RoomType.ENIGMA, new EnigmaResolution());
                break;

            case LEVER:
                newRoom = new Room(id, RoomType.LEVER, new LeverResolution());
                break;
            case TREASURE:
                newRoom = new Room(id, RoomType.TREASURE, new NormalResolution());
                break;

            default:
                newRoom = new Room(id, RoomType.NORMAL, new NormalResolution());
                break;
        }

        try {
            this.maze.addRoom(newRoom);
            this.gameTV.printMessage("Room added.");

        } catch (IllegalArgumentException e) {
            this.gameTV.printMessage("ERROR Duplicate room: " + e.getMessage());
        }
    }

    /**
     * Remove a room from the maze.
     *
     * @throws EmptyCollectionException If an operation attempts to access an empty data structure
     */
    private void removeRoom() throws EmptyCollectionException {
        String id = humanImporter.getString("Room ID: ").trim();
        IRoom room = maze.getRoom(id);

        if (room == null) {
            this.gameTV.printMessage("ERROR: Room does not exist.");
            return;
        }

        this.maze.removeRoom(id);
        this.gameTV.printMessage("Room removed.");
    }

    /**
     * Add a connection (hallway) between two rooms.
     *
     * @throws EmptyCollectionException If an operation attempts to access an empty data structure
     */
    private void addConnection() throws EmptyCollectionException {
        String fromId = humanImporter.getString("From: ").trim();
        String toId = humanImporter.getString("To: ").trim();

        IRoom roomA = maze.getRoom(fromId);
        IRoom roomB = maze.getRoom(toId);

        if (roomA == null || roomB == null) {
            this.gameTV.printMessage("ERROR: One or both room IDs do not exist.");
            return;
        }

        if (roomA.equals(roomB)) {
            this.gameTV.printMessage("ERROR: Cannot connect a room to itself.");
            return;
        }

        this.gameTV.printMessage("Valid Events: NONE, EXTRA_TURN, SWAP, STEP_BACK, BLOCK_TURN, LOSE_TURN");

        String eventType = humanImporter.getString("Event: ").trim().toUpperCase();
        IEvent event = EventFactory.create(eventType);

        if (event == null) {
            this.gameTV.printMessage("Invalid event. NONE was atribbutedf.");
            event = EventFactory.create("NONE");
        }

        try {
            maze.addHallway(roomA, roomB, event);
            this.gameTV.printMessage("Connection added.");

        } catch (IllegalArgumentException e) {
            this.gameTV.printMessage("ERROR: Connection failed (" + e.getMessage() + ")");
        }
    }

    /**
     * Remove a connection (hallway) between two rooms.
     *
     * @throws EmptyCollectionException If an operation attempts to access an empty data structure
     */
    private void removeConnection() throws EmptyCollectionException {
        String fromRoom = humanImporter.getString("From: ");
        String toRoom = humanImporter.getString("To: ");

        IRoom roomA = maze.getRoom(fromRoom);
        IRoom roomB = maze.getRoom(toRoom);

        this.maze.removeHallway(roomA, roomB);
    }

}