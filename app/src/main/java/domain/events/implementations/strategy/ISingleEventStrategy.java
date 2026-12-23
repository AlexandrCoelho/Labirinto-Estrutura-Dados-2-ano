package domain.events.implementations.strategy;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.events.IEvent;

public interface ISingleEventStrategy extends IEvent {
    void executeEvent(Player jogador) throws EmptyCollectionException;
}
