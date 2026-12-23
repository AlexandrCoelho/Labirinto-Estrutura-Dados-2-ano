package engine;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.events.IEvent;

public interface IEventDispatcher {
    void executeEvent(IEvent event, Player player) throws EmptyCollectionException;
}
