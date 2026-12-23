package domain.events;

/**
 * Abstract implementation of the {@link IEvent} interface.
 */
public abstract class Event implements IEvent {

    private final EventType type;

    /**
     * Constructs a new Event with a specific type.
     *
     * @param type The {@link EventType} category this event belongs to.
     */
    public Event(EventType type) {
        this.type = type;
    }

    /**
     * Retrieves the category/type of this event.
     *
     * @return The {@link EventType} enum value.
     */
    @Override
    public EventType getType() {
        return type;
    }
}
