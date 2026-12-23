package domain.graph.resolutions;

import customexceptions.EmptyCollectionException;
import domain.character.Player;
import domain.enigma.EnigmaChallenge;
import domain.enigma.EnigmaManager;
import ui.consola.IGameTracker; // Added

public class EnigmaResolution implements IRoomResolution {

    private EnigmaManager enigmas;
    private IGameTracker tracker;
    private boolean solved = false;

    public EnigmaResolution() {
        // Construtor vazio para permitir a criação durante a edição do mapa
    }

    public void setEnigmaManager(EnigmaManager enigmas) {
        this.enigmas = enigmas;
    }

    public void setGameTracker(IGameTracker tracker) {
        this.tracker = tracker;
    }

    @Override
    public void configure(ResolutionContext context) {
        if (context == null) {
            return;
        }
        this.enigmas = context.getEnigmaManager();
        this.tracker = context.getGameTracker();
    }

    @Override
    public boolean canAdvance() {
        return solved;
    }

    @Override
    public boolean resolve(Player player) throws EmptyCollectionException {
        if (enigmas == null || tracker == null) {
            System.err.println("EnigmaResolution not fully configured. EnigmaManager or IGameTracker is missing.");
            return false;
        }

        EnigmaChallenge enigma = enigmas.getNextEnigma();
        tracker.printEnigmaQuestion(enigma.getQuestion());

        String answer = player.getPlayerStrategy().answerEnigma(enigma.getQuestion(), enigma);

        boolean correct = answer != null && answer.equals(enigma.getAnswer());

        if (!correct) {
            tracker.onEnigmaFailed(player, null);
            player.logEnigma(false, enigma.getId());
            player.getNavigator().goBack(player);
            return true;
        }

        solved = true;
        tracker.onEnigmaSolved(player, null);
        player.logEnigma(true, enigma.getId());

        return false;
    }
}