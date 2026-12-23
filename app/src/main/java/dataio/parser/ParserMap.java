package dataio.parser;

import customexceptions.NotFoundException;
import dataio.parser.strategies.IParserStrategies;
import domain.events.IEvent;
import domain.graph.Hallway;
import dataio.importer.IDataFiles;
import domain.graph.IRoom;
import domain.graph.Maze;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import dataio.parser.strategies.EventParser;
import dataio.parser.strategies.HallwayParser;
import dataio.parser.strategies.RoomParser;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

/**
 * Implementation of the generic IParser interface and adapt  for converting JSON data into an  Maze.
 */
public class ParserMap implements IParser<Maze> {

    private final IDataFiles importer;

    private final IParserStrategies<IRoom> roomParser;
    private final IParserStrategies<IEvent> eventParser;
    private final IParserStrategies<Hallway> hallwayParser;

    /**
     * Constructs a new ParserMap.
     *
     * @param importer The data provider implementation used to read the file content.
     */
    public ParserMap(IDataFiles importer, IParserStrategies<IRoom> roomParser, IParserStrategies<IEvent> eventParser, IParserStrategies<Hallway> hallwayParser) {
        this.importer = importer;
        this.roomParser = roomParser;
        this.eventParser = eventParser;
        this.hallwayParser = hallwayParser;
    }

    /**
     * Parses a JSON file located at the specified path and constructs a Maze instance.
     *
     * @param path The file path to the JSON map file.
     * @return A fully constructed {@link Maze} object containing the parsed rooms and connections.
     */
    @Override
    public Maze parse(String path) {

        Maze maze = new Maze();
        UnorderedListADT<IRoom> roomList = new ArrayUnorderedList<>();

        try {
            String jsonString = importer.getData(path);
            JSONObject root = (JSONObject) new JSONParser().parse(jsonString);

            JSONArray salasJson = (JSONArray) root.get("rooms");
            if (salasJson == null) {
                throw new IllegalArgumentException("JSON without field 'rooms'.");
            }

            for (Object rooms : salasJson) {
                JSONObject roomJson = (JSONObject) rooms;

                IRoom room = roomParser.parse(roomJson);
                roomList.addToRear(room);

                maze.addRoom(room);
            }

            if (hallwayParser instanceof HallwayParser tmp) {
                tmp.setRooms(roomList);
            }

            JSONArray halwaysJson = (JSONArray) root.get("hallway");

            if (halwaysJson == null) {
                throw new IllegalArgumentException("JSON without field  'hallway'.");
            }

            for (Object hallways : halwaysJson) {
                JSONObject hallwayJson = (JSONObject) hallways;

                Hallway hallway = hallwayParser.parse(hallwayJson);
                maze.addHallway(hallway.getRoomA(), hallway.getRoomB(), hallway.getEvent());
            }

            return maze;

        } catch (Exception e) {
            throw new NotFoundException("Map Loader Failed: " + e.getMessage());
        }
    }
}
