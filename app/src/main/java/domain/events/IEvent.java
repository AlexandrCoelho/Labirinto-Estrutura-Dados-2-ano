package domain.events;

/**
 * Interface defining the contract for generic game events.
 */
public interface IEvent {

    /**
     * Retrieves the specific classification of this event.
     *
     * @return The {@link EventType} enum value corresponding to this event.
     */
    EventType getType();
}