package domain.graph;

import domain.graph.resolutions.IRoomResolution;

public class Room implements IRoom {

    private final String id;
    private final RoomType type;
    private final IRoomResolution resolution;

    public Room(String id, RoomType type, IRoomResolution resolution) {
        this.id = id;
        this.type = type;
        this.resolution = resolution;
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public RoomType getType() {
        return this.type;
    }

    public IRoomResolution getResolution() {
        return this.resolution;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id='" + id + '\'' +
                ", type=" + type.toString();
    }
}