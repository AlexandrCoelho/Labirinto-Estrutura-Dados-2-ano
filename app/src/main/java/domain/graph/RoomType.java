package domain.graph;

/**
 * Enumerates the functional categories of rooms within the Maze graph.
 */
public enum RoomType {

    /**
     * A room containing a challenge or puzzle that must be solved.
     */
    ENIGMA("Enigma Room"),

    /**
     * A standard room with no special properties or events.
     */
    NORMAL("Normal Room"),

    /**
     * The target destination containing the game's objective.
     */
    TREASURE("Treasure Room"),

    /**
     * A room containing interactive mechanisms levers.
     */
    LEVER("Lever Room"),

    /**
     * A valid spawn point for players entering the maze.
     */
    ENTRANCE("Entrance Room");

    private final String displayName;

    /**
     * Constructs a new RoomType with a human-readable label.
     *
     * @param displayName The string used for UI display.
     */
    RoomType(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Returns the human-readable name of the room type.
     *
     * @return The display name (e.g., "Enigma Room").
     */
    @Override
    public String toString() {
        return displayName;
    }

    /**
     * Resolves a string input to a corresponding RoomType.
     *
     * @param string The string representation to resolve.
     * @return The matching RoomType, or null if the input is null or no match is found.
     */
    public static RoomType fromString(String string) {
        if (string == null) {
            return null;
        }

        for (RoomType type : values()) {
            if (type.displayName.equalsIgnoreCase(string) || type.name().equalsIgnoreCase(string)) {
                return type;
            }
        }

        return null;
    }
}