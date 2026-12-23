// Java
package dataio.parser.strategies;

import domain.graph.Hallway;
import domain.graph.IRoom;
import org.json.simple.JSONObject;
import domain.events.IEvent;
import utilitiesImpl.adt.listas.UnorderedListADT;

/**
 * Strategy implementation responsible for parsing Hallway objects  from JSON.
 */
public class HallwayParser implements IParserStrategies<Hallway> {

    private final IParserStrategies<IEvent> eventParser;
    private UnorderedListADT<IRoom> rooms;

    /**
     * Constructs a HallwayParser.
     *
     * @param eventParser The strategy to parse events.
     */
    public HallwayParser(IParserStrategies<IEvent> eventParser) {
        this.eventParser = eventParser;
    }

    /**
     * Parses a JSON object to create a Hallway connection between two rooms.
     *
     * @param jsonObject The JSON object containing the hallway data.
     * @return Hallway object linking two specific Room instances.
     * @throws IllegalArgumentException If either the source or destination
     * room IDs cannot be found in the provided list of rooms.
     */
    @Override
    public Hallway parse(JSONObject jsonObject) {
        String fromId = (String) jsonObject.get("from");
        String toId = (String) jsonObject.get("to");

        IRoom fromRoom = this.findRoom(fromId);
        IRoom toRoom = this.findRoom(toId);

        if (fromRoom == null || toRoom == null) {
            throw new IllegalArgumentException("Invalid hallway: " + fromId + " <-> " + toId);
        }

        JSONObject eventJson = (JSONObject) jsonObject.get("evento");
        IEvent event = null;

        if (eventJson != null) {
            event = eventParser.parse(eventJson);
        }

        return new Hallway(fromRoom, toRoom, event);
    }

    /**
     * Method to search for a room by its ID .
     *
     * @param id The unique identifier of the room to find.
     * @return The Room object if found, otherwise null.
     */
    private IRoom findRoom(String id) {
        for (IRoom room : rooms) {
            if (room.getId().equals(id)) {

                return room;
            }
        }

        return null;
    }

    /**
     * Crucial setter to allow us to successfuly DI on configuration
     * @param rooms
     */
    public void setRooms(UnorderedListADT<IRoom> rooms) {
        this.rooms = rooms;
    }
}