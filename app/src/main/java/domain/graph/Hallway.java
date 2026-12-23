package domain.graph;

import domain.events.IEvent;

/**
 * Represents a connection (Hallway) between two rooms in the game map.
 */
public class Hallway {

    private final IRoom roomA;
    private final IRoom roomB;
    private final IEvent event;

    /**
     * Constructs a new Hallway connecting two specific rooms.
     *
     * @param roomA The first room endpoint.
     * @param roomB The second room endpoint.
     * @param event An {@link IEvent} associated with this hallway (can be null).
     */
    public Hallway(IRoom roomA, IRoom roomB, IEvent event) {
        this.roomA = roomA;
        this.roomB = roomB;
        this.event = event;
    }

    /**
     * Retrieves the first room connected by this hallway.
     *
     * @return The first {@link IRoom} instance.
     */
    public IRoom getRoomA() {
        return roomA;
    }

    /**
     * Retrieves the second room connected by this hallway.
     *
     * @return The second {@link IRoom} instance.
     */
    public IRoom getRoomB() {
        return roomB;
    }

    /**
     * Retrieves the event associated with this hallway, if any.
     *
     * @return The {@link IEvent} instance, or null if none exists.
     */
    public IEvent getEvent() {
        return event;
    }

    /**
     * Checks if this hallway specifically connects the two provided rooms.
     *
     * @param a The first room to check.
     * @param b The second room to check.
     * @return true if this hallway links room A and room B;false otherwise.
     */
    public boolean isConnected(IRoom a, IRoom b) {
        return (roomA.equals(a) && roomB.equals(b)) || (roomA.equals(b) && roomB.equals(a));
    }

    /**
     * Returns a string representation of the hallway.
     *
     * @return A string describing the connection.
     */
    @Override
    public String toString() {
        return roomA.getId() + " <-> "
                + roomB.getId()
                + (event != null ? " ["
                + event.getType().toString()
                + "]" : "");
    }
}
