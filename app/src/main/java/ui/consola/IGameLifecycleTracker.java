package ui.consola;

import domain.character.Player;

/**
 * Interface for tracking game lifecycle events (start, end, victory, timeout)
 */
public interface IGameLifecycleTracker {
    
    /**
     * Called when the game starts
     */
    void onGameStart();
    
    /**
     * Called when a player wins the game
     * @param winner The winning player
     */
    void onVictory(Player winner);
    
    /**
     * Called when the game ends due to timeout
     * @param winner The winner (if any) when timeout occurs
     */
    void onTimeout(Player winner);
}
