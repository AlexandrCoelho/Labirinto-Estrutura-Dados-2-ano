package domain.events.implementations;

import domain.events.Event;
import domain.events.EventType;

/**
 * Represents an absent of a event.
 */
public class NoneEvent extends Event {

    /**
     * Constructs a new NoneEvent.
     */
    public NoneEvent() {
        super(EventType.NONE);
    }

}
