package domain.events.implementations;


import domain.character.Player;
import domain.events.Event;
import domain.events.EventType;
import domain.events.implementations.strategy.ISingleEventStrategy;

/**
 * Represents a event that makes the player lose a turn.
 */
public class LoseTurnEvent extends Event implements ISingleEventStrategy {

    /**
     * Constructs a new LoseTurnEvent.
     */
    public LoseTurnEvent() {
        super(EventType.LOSE_TURN);
    }

    /**
     * Executes the logic of event on the target player.
     *
     * @param player The player receiving the bonus turn.
     */
    @Override
    public void executeEvent(Player player) {
        player.addBlockedTurns(1);
    }

}
