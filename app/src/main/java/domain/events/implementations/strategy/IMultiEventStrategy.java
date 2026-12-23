package domain.events.implementations.strategy;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.events.IEvent;
import engine.PlayerQueue;

public interface IMultiEventStrategy extends IEvent {
    void executeEvent(Player jogador, PlayerQueue queue) throws EmptyCollectionException;
}
