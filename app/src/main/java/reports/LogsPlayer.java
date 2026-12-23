package reports;

/**
 * Class representing a single recorded action within a player's history.
 */
public class LogsPlayer {

    private final String action;
    private final String from;
    private final String description;
    private final boolean success;


    /**
     * Constructs a new log entry.
     *
     * @param action The type of the action.
     * @param from The room ID where the action occurred.
     * @param description Contextual details about the action.
     * @param success The boolean outcome of the action.
     */
    public LogsPlayer(String action, String from, String description, boolean success) {
        this.action = action;
        this.from = from;
        this.description = description;
        this.success = success;
    }

    /**
     * Retrieves the category of this action.
     *
     * @return A string representing the action type.
     */
    public String getAction() {
        return action;
    }

    /**
     * Retrieves the location identifier where this action occurred.
     *
     * @return The ID of the room.
     */
    public String getFrom() {
        return from;
    }

    /**
     * Retrieves the description or specific ID associated with this action.
     *
     * @return A string containing details .
     */
    public String getDescription() {
        return description;
    }

    /**
     * Checks if the action was successful.
     *
     * @return true if the player succeeded, false otherwise.
     */
    public boolean isSuccess() {
        return success;
    }
}