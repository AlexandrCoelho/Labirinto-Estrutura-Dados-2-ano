package domain.graph;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.resolutions.IRoomResolution;

public interface IRoom {

    String getId();

    RoomType getType();

    IRoomResolution getResolution();
}