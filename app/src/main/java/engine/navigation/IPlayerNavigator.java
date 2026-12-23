package engine.navigation;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;

import java.util.Iterator;

/**
 * Interface defining the navigation strategy for a player.
 */
public interface IPlayerNavigator {

    /**
     * Determines which room the player will visit next.
     *
     * @param player The player entity making the decision.
     * @param neighbors An iterator containing the available adjacent rooms.
     * @return The {@link IRoom} selected as the destination.
     * @throws EmptyCollectionException If the list of neighbors is empty or processing fails.
     */
    IRoom chooseNextRoom(Player player, Iterator<IRoom> neighbors) throws EmptyCollectionException;

    /**
     * Executes the standard movement logic.
     *
     * @param player The player entity to move.
     * @param nextRoom The destination room.
     * @throws EmptyCollectionException If an error occurs during the move operation.
     */
    void move(Player player, IRoom nextRoom) throws EmptyCollectionException;

    /**
     * Forces the player to retreat to their previous position.
     *
     * @param player The player entity performing the backtrack.
     * @throws EmptyCollectionException If the player has no history to return to.
     */
    void goBack(Player player) throws EmptyCollectionException;

}