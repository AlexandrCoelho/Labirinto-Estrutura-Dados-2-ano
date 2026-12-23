package ui.consola;

import domain.character.Player;

/**
 * Implementation of enigma tracking
 */
public class EnigmaTracker implements IEnigmaTracker {

    @Override
    public void printEnigmaQuestion(String question) {
        System.out.println("ENIGMA: " + question);
    }

    @Override
    public void onEnigmaSolved(Player player, String id) {
        System.out.println("Nice ONE!: " + player.getName() + " you nailed it! ");
    }

    @Override
    public void onEnigmaFailed(Player player, String id) {
        System.out.println("Failed!: " + player.getName() + " better luck next time! " + id);
    }
}
