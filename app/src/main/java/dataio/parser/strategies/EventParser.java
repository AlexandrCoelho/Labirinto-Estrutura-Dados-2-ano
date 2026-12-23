package dataio.parser.strategies;

import domain.events.implementations.*;
import domain.events.IEvent;
import org.json.simple.JSONObject;

/**
 * Strategy implementation responsible for parsing game events from JSON.
 */
public class EventParser implements IParserStrategies<IEvent> {

    /**
     * Parses a JSON object to create a specific IEvent instance.
     *
     * @param json The JSON object containing the event configuration.
     * @return A concrete implementation of IEvent, or null if the input is null.
     * @throws IllegalArgumentException If the "type" field is missing or if the type is unknown.
     */
    @Override
    public IEvent parse(JSONObject json) {

        String typeRaw = (String) json.get("type");
        if (typeRaw == null) {
            throw new IllegalArgumentException("Event type missing in JSON object: " + json);
        }

        String type = typeRaw.trim().toUpperCase();

        switch (type) {
            case "NONE":
                return new NoneEvent();

            case "LOSE_TURN":
                return new LoseTurnEvent();

            case "EXTRA_TURN":
                return new ExtraTurnEvent();

            case "STEP_BACK":
                long steps = (long) json.getOrDefault("steps", 1L);
                return new StepBackEvent((int) steps);

            case "SWAP":
                return new SwapEvent();

            case "BLOCK_PATH":
                long turns = (long) json.getOrDefault("turns", 1L);
                return new BlockTurnEvent((int) turns);

            case "SHUFFLE":
                return new ShuffleAllEvent();

            default:
                throw new IllegalArgumentException("Unknown event type: " + type);
        }
    }
}