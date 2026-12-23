package engine.navigation;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;
import dataio.importer.IDataHuman;

import java.util.Iterator;

/**
 * Implementation of {@link IPlayerNavigator} the navigation strategy for human players.
 */
public class HumanNavigator implements IPlayerNavigator {

    private final IDataHuman importer;

    /**
     * Constructs a HumanNavigator with a specific input handler.
     *
     * @param importer The {@link IDataHuman} interface used to present options and capture user choices.
     */
    public HumanNavigator(IDataHuman importer) {
        this.importer = importer;
    }

    /**
     * Prompts the human user to select the next room to visit.
     *
     * @param player    The player entity (unused in this specific logic, but required by interface).
     * @param neighbors An iterator containing the available adjacent rooms.
     * @return The {@link IRoom} selected by the user.
     */
    @Override
    public IRoom chooseNextRoom(Player player, Iterator<IRoom> neighbors) {
        return importer.getIdOptions("Choose your next room:", neighbors);
    }

    /**
     * Executes the movement of the player to the specified room.
     *
     * @param player   The player entity to move.
     * @param nextRoom The destination room.
     */
    @Override
    public void move(Player player, IRoom nextRoom) {
        player.moveTo(nextRoom);
    }


    /**
     * Moves the player back to the previous room in their history.
     *
     * @param player The player entity performing the go back.
     * @throws EmptyCollectionException If the history stack is empty (though the size check usually prevents this).
     */
    @Override
    public void goBack(Player player) throws EmptyCollectionException {
        if (player.getPathHistory().size() < 2) {
            return;
        }

        player.getPathHistory().pop();
        IRoom previous = player.getPathHistory().peek();

        player.forcePosition(previous);
    }

}