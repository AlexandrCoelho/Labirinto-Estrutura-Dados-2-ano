package engine;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.events.IEvent;
import domain.events.implementations.strategy.IMultiEventStrategy;
import domain.events.implementations.strategy.ISingleEventStrategy;

/**
 * Responsible for handling and executing game events.
 */
public class EventDispatcher implements IEventDispatcher {

    private final PlayerQueue queue;

    /**
     * Constructs a new EventDispatcher.
     *
     * @param queue The active {@link PlayerQueue} containing all participants.
     */
    public EventDispatcher(PlayerQueue queue) {
        this.queue = queue;
    }

    /**
     * Processes and executes a specific event for a given player.
     *
     * @param event  The {@link IEvent} to be executed. If {@code null}, the method returns immediately.
     * @param player The {@link Player} triggering or being affected by the event.
     * @throws EmptyCollectionException If the event logic tries to access an empty queue or collection improperly.
     */
    @Override
    public void executeEvent(IEvent event, Player player) throws EmptyCollectionException {

        if (event == null || !player.canMove()) {
            return;
        }

        if (event instanceof IMultiEventStrategy multi) {
            multi.executeEvent(player, queue);

        } else if (event instanceof ISingleEventStrategy single) {
            single.executeEvent(player);
        }
    }

}