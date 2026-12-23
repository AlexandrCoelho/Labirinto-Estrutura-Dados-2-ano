package ui.consola;

import domain.character.Player;

/**
 * Implementation of game lifecycle tracking
 */
public class GameLifecycleTracker implements IGameLifecycleTracker {

    @Override
    public void onGameStart() {
        System.out.println("=========================================");
        System.out.println("      Good Luck!");
        System.out.println("=========================================\n");
    }

    @Override
    public void onVictory(Player winner) {
        System.out.println("\n#########################################");
        System.out.println("           Maze Master!");
        System.out.println("    Congratulations: " + winner.getName());
        System.out.println("#########################################\n");
    }

    @Override
    public void onTimeout(Player winner) {
        System.out.println(winner.getName() + " wins by timeout!");
    }
}
