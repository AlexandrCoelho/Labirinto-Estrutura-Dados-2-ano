package ui.consola;

import domain.character.Player;
import domain.events.IEvent;

/**
 * Interface for tracking game events
 */
public interface IEventTracker {
    
    /**
     * Called when an event is successfully applied to a player
     * @param player The player affected by the event
     * @param event The event that was applied
     */
    void onEventApplied(Player player, IEvent event);
    
    /**
     * Called when an event could not be applied to a player
     * @param player The player for whom the event was not applied
     */
    void onEventNoApplied(Player player);
}
