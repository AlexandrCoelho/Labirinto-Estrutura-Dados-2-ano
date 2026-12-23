package domain.graph;

import domain.graph.resolutions.EnigmaResolution;
import domain.graph.resolutions.IRoomResolution;
import domain.graph.resolutions.LeverResolution;
import domain.graph.resolutions.NormalResolution;

public class RoomFactory {

    public IRoom createNormalRoom(String id, RoomType type) {
        IRoomResolution resolution = new NormalResolution();
        return new Room(id, type, resolution);
    }

    public IRoom createEnigmaRoom(String id) {
        IRoomResolution resolution = new EnigmaResolution();
        return new Room(id, RoomType.ENIGMA, resolution);
    }

    public IRoom createLeverRoom(String id) {
        IRoomResolution resolution = new LeverResolution();
        return new Room(id, RoomType.LEVER, resolution);
    }

    public IRoom createTreasureRoom(String id) {
        IRoomResolution resolution = new NormalResolution();
        return new Room(id, RoomType.TREASURE, resolution);
    }
}