package domain.events.implementations;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.events.implementations.strategy.ISingleEventStrategy;
import domain.events.Event;
import domain.events.EventType;

/**
 * Represents a event that makes the players Step Back.
 */
public class StepBackEvent extends Event implements ISingleEventStrategy {

    private final int steps;

    /**
     * Constructs a new BlockTurnEvent.
     *
     * @param steps The number of rooms the player goes back.
     */
    public StepBackEvent(int steps) {
        super(EventType.STEP_BACK);
        this.steps = steps;
    }

    /**
     * Executes the blocking logic on the target player.
     *
     * @param player The player triggering the event.
     */
    @Override
    public void executeEvent(Player player) throws EmptyCollectionException {
        player.getNavigator().goBack(player);
    }

    /**
     * Retrieves the number of the steps.
     *
     * @return The number of steps associated with this event.
     */
    public int getSteps() {
        return steps;
    }
}
