package domain.events.implementations;


import domain.character.Player;
import domain.events.Event;
import domain.events.EventType;
import domain.events.implementations.strategy.ISingleEventStrategy;

/**
 * Represents an event that block a turn for the player.
 */
public class BlockTurnEvent extends Event implements ISingleEventStrategy {
    private int manyTimes;

    /**
     * Constructs a new BlockTurnEvent.
     *
     * @param manyTimes The number of turns the player acts as blocked.
     */
    public BlockTurnEvent(int manyTimes) {
        super(EventType.BLOCK_PATH);
        this.manyTimes = manyTimes;
    }

    /**
     * Executes the blocking logic on the target player.
     *
     * @param player The player triggering the event.
     */
    @Override
    public void executeEvent(Player player ) {
        player.addBlockedTurns(manyTimes);
    }

    /**
     * Retrieves the duration of the block penalty.
     *
     * @return The number of turns associated with this event.
     */
    public int getManyTimes() {
        return manyTimes;
    }

}
