package ui.consola;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.graph.IRoom;
import utilitiesImpl.adt.StackADT;

/**
 * Interface for tracking player actions and movements
 */
public interface IPlayerActionTracker {

    void printPathHistory(StackADT<IRoom> history) throws EmptyCollectionException;

    void brokenFeet();

    void newShoes();

    /**
     * Called when a player's turn starts
     * @param player The player whose turn is starting
     */
    void onTurnStart(Player player);

    /**
     * Called when a player is blocked and cannot move
     * @param player The blocked player
     */
    void onPlayerBlocked(Player player);

    /**
     * Called when a player has no available neighbors to move to
     * @param player The player with no available moves
     */
    void onNoNeighbors(Player player);

    /**
     * Called when a player moves from one room to another
     * @param player The player moving
     * @param from The room the player is leaving
     * @param to The room the player is entering
     */
    void onMove(Player player, IRoom from, IRoom to);

    /**
     * Called when a player pulls a lever
     * @param player The player pulling the lever
     * @param roomId The ID of the room where the lever was pulled
     */
    void onLeverPulled(Player player, String roomId);
}
