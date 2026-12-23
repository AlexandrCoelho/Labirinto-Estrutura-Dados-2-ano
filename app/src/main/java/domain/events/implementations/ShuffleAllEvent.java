package domain.events.implementations;

import domain.character.Player;
import domain.events.implementations.strategy.IMultiEventStrategy;
import engine.PlayerQueue;
import domain.events.Event;
import domain.events.EventType;

/**
 * Represents a event that makes the players sfuffle.
 */
public class ShuffleAllEvent extends Event implements IMultiEventStrategy {

    /**
     * Constructs a new ShuffleAllEvent.
     */
    public ShuffleAllEvent() {
        super(EventType.SHUFFLE);
    }

    /**
     * Executes the logic in all players.
     *
     * @param player The player receiving the bonus turn.
     */
    @Override
    public void executeEvent(Player player, PlayerQueue queue) {
        queue.shufflePositions();
    }
}