package dataio.parser.strategies;

import domain.graph.IRoom;
import domain.graph.RoomFactory;
import domain.graph.RoomType;
import org.json.simple.JSONObject;

public class RoomParser implements IParserStrategies<IRoom> {
    private final RoomFactory roomFactory;


    public RoomParser(RoomFactory roomFactory) {
        this.roomFactory = roomFactory;

    }

    /**
     * Parses a JSON object to create a Room instance using RoomFactory.
     *
     * @param json The JSON object containing the room data.
     * @return A concrete instance of IRoom.
     * @throws IllegalArgumentException If the JSON is invalid.
     */
    @Override
    public IRoom parse(JSONObject json) {
        if (json == null) {
            throw new IllegalArgumentException("Room JSON cannot be null");
        }

        String id = (String) json.get("id");
        String name = (String) json.get("name");
        String typeString = (String) json.get("type");

        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Room missing 'id'");
        }

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Room missing 'name'");
        }

        if (typeString == null) {
            throw new IllegalArgumentException("Room missing 'type'");
        }

        RoomType type = RoomType.fromString(typeString);

        switch (type) {
            case ENTRANCE:
                return roomFactory.createNormalRoom(id, RoomType.ENTRANCE);

            case NORMAL:
                return roomFactory.createNormalRoom(id, RoomType.NORMAL);

            case ENIGMA:
                return roomFactory.createEnigmaRoom(id);

            case LEVER:
                return roomFactory.createLeverRoom(id);

            case TREASURE:
                return roomFactory.createTreasureRoom(id);

            default:
                throw new IllegalArgumentException("Unsupported RoomType: " + type);
        }
    }
}