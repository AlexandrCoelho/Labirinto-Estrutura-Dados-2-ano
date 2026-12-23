package launcher.workshop;

import customexceptions.EmptyCollectionException;
import domain.events.IEvent;
import domain.events.implementations.BlockTurnEvent;
import domain.events.implementations.StepBackEvent;
import domain.graph.Hallway;
import domain.graph.IRoom;
import domain.graph.Maze;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import java.util.Iterator;

/**
 * A class responsible for converting a {@link Maze} domain object into a JSON representation.
 */
public class MapBuilder {

    private final Maze maze;

    /**
     * Constructs a new MapBuilder for the specified maze.
     *
     * @param maze The {@link Maze} object that will be converted to JSON.
     */
    public MapBuilder(Maze maze) {
        this.maze = maze;
    }

    /**
     * Constructs the JSON representation of the maze.
     *
     * @return A {@link JSONObject} representing the complete maze structure.
     */
    public JSONObject build() throws EmptyCollectionException {

        JSONObject root = new JSONObject();
        JSONArray roomsJson = new JSONArray();

        Iterator<IRoom> roomIterator = this.maze.getAllRoom();

        while (roomIterator.hasNext()) {
            IRoom room = roomIterator.next();

            JSONObject roomJson = new JSONObject();

            roomJson.put("id", room.getId());
            roomJson.put("type", room.getType().toString());

            roomsJson.add(roomJson);
        }

        JSONArray connectionsJson = new JSONArray();

        UnorderedListADT<Hallway> roomsTmp = new ArrayUnorderedList<>();
        Iterator<Hallway> iterator = this.maze.getHallwayList();

        while (iterator.hasNext()) {
            Hallway tmpHallway = iterator.next();

            IRoom roomA = tmpHallway.getRoomA();
            IRoom roomB = tmpHallway.getRoomB();

            boolean isConnected = tmpHallway.isConnected(roomA, roomB);
            if (!isConnected) {
                continue;
            }

            roomsTmp.addToRear(tmpHallway);

            JSONObject hallwayConnections = new JSONObject();

            hallwayConnections.put("from", roomA.getId());
            hallwayConnections.put("to", roomB.getId());

            JSONObject eventJson = hallwayJson(tmpHallway);

            hallwayConnections.put("event", eventJson);
            connectionsJson.add(hallwayConnections);
        }

        root.put("rooms", roomsJson);
        root.put("hallway", connectionsJson);

        return root;
    }

    /**
     * Method to serialize hallway events into a JSON object.
     *
     * @param hallway The {@link Hallway} to check for events.
     * @return A {@link JSONObject} containing the event type and specific attributes, or type "NONE" if no event exists.
     */
    private JSONObject hallwayJson(Hallway hallway) {
        IEvent event = hallway.getEvent();
        JSONObject eventJson = new JSONObject();

        if (event == null) {
            eventJson.put("type", "NONE");
        } else {
            eventJson.put("type", event.getType());
        }

        if (event instanceof StepBackEvent stepBackEvent) {
            eventJson.put("steps", stepBackEvent.getSteps());
        }

        if (event instanceof BlockTurnEvent blockTurnEvent) {
            eventJson.put("turns", blockTurnEvent.getManyTimes());
        }

        return eventJson;
    }


}