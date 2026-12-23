package domain.events.implementations;

import domain.character.Player;
import domain.events.implementations.strategy.IMultiEventStrategy;
import domain.graph.IRoom;
import engine.PlayerQueue;
import domain.events.Event;
import domain.events.EventType;


/**
 * Represents a event that swaps the positions of two players.
 */
public class SwapEvent extends Event implements IMultiEventStrategy {

    /**
     * Constructs a new SwapEvent.
     */
    public SwapEvent() {
        super(EventType.SWAP);
    }

    /**
     * Executes the position swap logic.
     *
     * @param player The player triggering the event .
     * @param queue  The queue containing all participants, used to find the other player to swap.
     */
    @Override
    public void executeEvent(Player player, PlayerQueue queue) {

        if (queue.size() <= 1) {
            return;
        }

        Player target = queue.playerRandomSwap(player);

        if (target == null) {
            return;
        }

        IRoom roomPlayer = player.getCurrentRoom();
        IRoom roomTarget = target.getCurrentRoom();

        player.forcePosition(roomTarget);
        target.forcePosition(roomPlayer);

        player.logEvent("SWAPPED positions with " + target.getName());
        target.logEvent("SWAPPED positions with " + player.getName());
    }

}