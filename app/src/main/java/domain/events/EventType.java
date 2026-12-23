package domain.events;

/**
 * Enumerates the various types of events that can trigger when traversing a {@link domain.graph.Hallway}.
 */
public enum EventType {

    /**
     * Represents a standard hallway traversal with no special effects.
     */
    NONE("No event"),

    /**
     * Grants the player an immediate additional turn.
     */
    EXTRA_TURN("You got an EXTRA TURN"),

    /**
     * Triggers a mechanic where two players exchange positions.
     */
    SWAP("Swapping"),

    /**
     * Penalizes the player by skipping their next move.
     */
    LOSE_TURN("You LOST your TURN"),

    /**
     * Indicates that the path cannot be traversed further .
     */
    BLOCK_PATH("This path is BLOCKED!"),

    /**
     * Forces the player to retreat a specific number of rooms.
     */
    STEP_BACK("Stepping BACK"),

    /**
     * Randomizes the positions of all players in the game.
     */
    SHUFFLE("All players will get SHUFFLED!"),

    /**
     * Represents a wild creature encounter.
     */
    WILD_ENCOUNTER("A wild creature appeared!"),

    /**
     * Represents a battle between players.
     */
    PVP_BATTLE("PvP Battle started!");

    private final String displayName;

    /**
     * Constructs a new EventType with a display-friendly message.
     *
     * @param displayName The string representation used in UI logs and notifications.
     */
    EventType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the human-readable description of the event.
     *
     * @return The display string associated with the event.
     */
    @Override
    public String toString() {
        return displayName;
    }
}