package ui.consola;

import domain.character.Player;
import domain.events.IEvent;

/**
 * Implementation of event tracking
 */
public class EventTracker implements IEventTracker {

    @Override
    public void onEventApplied(Player player, IEvent event) {
        System.out.println("Event: " + event.getType().toString() + " applied to: " + player.getName());
    }

    @Override
    public void onEventNoApplied(Player player) {
        System.out.println("Something happened, felt like an Event");
    }
}
