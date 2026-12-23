package domain.graph.resolutions;

import customexceptions.EmptyCollectionException;
import domain.character.Player;

/**
 * Interface representing a room with dynamic state behavior.
 */
public interface IRoomResolution {

    default void configure(ResolutionContext context) {

    }

    /**
     * Updates the room's status to indicate its specific challenge has been completed.
     *
     * @return
     */
    boolean resolve(Player player) throws EmptyCollectionException;

    boolean canAdvance();
}
