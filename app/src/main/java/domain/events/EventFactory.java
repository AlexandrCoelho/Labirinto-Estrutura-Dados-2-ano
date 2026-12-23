package domain.events;

import domain.events.implementations.*;

/**
 * Factory class responsible for creating instances of game events.
 */
public class EventFactory {

    /**
     * Creates a specific event instance based on the provided type string.
     *
     * @param type The string identifier for the desired event (e.g., "SWAP", "lose_turn").
     * @return A new instance of the corresponding {@link IEvent} implementation.
     * @throws IllegalArgumentException If the provided type string does not match any known event.
     */
    public static IEvent create(String type) {

        switch (type.toUpperCase()) {
            case "NONE":
                return new NoneEvent();

            case "EXTRA_TURN":
                return new ExtraTurnEvent();

            case "SWAP":
                return new SwapEvent();

            case "STEP_BACK":
                return new StepBackEvent(1);

            case "LOSE_TURN":
                return new LoseTurnEvent();

            case "SHUFFLE_ALL":
                return new ShuffleAllEvent();

            case "BLOCK_TURN":
                return new BlockTurnEvent(1);

            case "WILD_ENCOUNTER":
                return new WildEncounterEvent();

            case "PVP_BATTLE":
                return new PvPBattleEvent();

            default:
                throw new IllegalArgumentException("Unknown event type: " + type);
        }
    }
}