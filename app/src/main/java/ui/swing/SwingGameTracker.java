package ui.swing;

import domain.character.Player;
import ui.consola.GameTracker;

import static javax.swing.JOptionPane.showMessageDialog;

public class SwingGameTracker extends GameTracker {

    private final GameWindow window;

    public SwingGameTracker(GameWindow window) {
        super();
        this.window = window;
    }

    @Override
    public void printEnigmaQuestion(String question) {
        // Print to console log
        window.appendText("ENIGMA: " + question);

        // Also show a Popup because it's important!
        showMessageDialog(window, question, "Enigma Challenge", javax.swing.JOptionPane.QUESTION_MESSAGE);
    }

    @Override
    public void onEnigmaSolved(Player player, String enigmaId) {
        window.appendText("Nice ONE!: " + player.getName() + " solved it!");
    }

    @Override
    public void onEnigmaFailed(Player player, String enigmaId) {
        window.appendText("Failed!: " + player.getName() + " got it wrong.");
    }

    @Override
    public void newShoes() {
        window.appendText("You just got brand new shoes!!");
    }

    // We can override others if we want them in the log window instead of SysOut
    // For now, these are the critical text ones. The movement ones are handled by visual updates.
}
