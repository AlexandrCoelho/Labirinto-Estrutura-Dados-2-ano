package domain.graph.resolutions;

import domain.enigma.EnigmaManager;
import ui.consola.IGameTracker; // Added

public class ResolutionContext {

    private final EnigmaManager enigmaManager;
    private final IGameTracker gameTracker;

    public ResolutionContext(EnigmaManager enigmaManager, IGameTracker gameTracker) {
        this.enigmaManager = enigmaManager;
        this.gameTracker = gameTracker;
    }

    public EnigmaManager getEnigmaManager() {
        return enigmaManager;
    }

    public IGameTracker getGameTracker() {
        return gameTracker;
    }
}
