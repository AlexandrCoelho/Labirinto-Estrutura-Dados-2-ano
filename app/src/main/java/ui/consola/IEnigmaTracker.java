package ui.consola;

import domain.character.Player;

/**
 * Interface for tracking enigma-related events
 */
public interface IEnigmaTracker {
    
    /**
     * Prints an enigma question to the player
     * @param question The enigma question text
     */
    void printEnigmaQuestion(String question);
    
    /**
     * Called when a player successfully solves an enigma
     * @param player The player who solved the enigma
     * @param enigmaId The ID of the solved enigma
     */
    void onEnigmaSolved(Player player, String enigmaId);
    
    /**
     * Called when a player fails to solve an enigma
     * @param player The player who failed
     * @param enigmaId The ID of the failed enigma
     */
    void onEnigmaFailed(Player player, String enigmaId);
}
