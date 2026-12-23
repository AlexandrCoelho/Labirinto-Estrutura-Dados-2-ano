package domain.events.implementations;

import domain.character.Player;
import domain.events.Event;
import domain.events.EventType;
import domain.events.implementations.strategy.ISingleEventStrategy;

/**
 * Represents a event that grants the player an additional turn.
 */
public class ExtraTurnEvent extends Event implements ISingleEventStrategy {

    /**
     * Constructs a new ExtraTurnEvent.
     */
    public ExtraTurnEvent() {
        super(EventType.EXTRA_TURN);
    }

    /**
     * Executes the logic of event on the target player.
     *
     * @param player The player receiving the bonus turn.
     */
    @Override
    public void executeEvent(Player player) {
        player.addExtraTurns(1);
    }
}
