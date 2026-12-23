package domain.graph.resolutions;


import domain.character.Player;
import ui.consola.IGameTracker; // Added

public class LeverResolution implements IRoomResolution {

    private IGameTracker tracker;
    private boolean solved = false;

    @Override
    public boolean canAdvance() {
        return solved;
    }

    @Override
    public void configure(ResolutionContext context) {
        if (context == null) {
            return;
        }

        this.tracker = context.getGameTracker();
    }

    @Override
    public boolean resolve(Player player) {

        tracker.onLeverPulled(player, null);

        if (!solved) {
            if (Math.random() < 0.5) {
                player.addBlockedTurns(2);
                tracker.brokenFeet();
            } else {
                tracker.newShoes();
                player.addExtraTurns(2);
            }

            solved = true;
            player.logLever(true, null);
        }

        return false;
    }
}