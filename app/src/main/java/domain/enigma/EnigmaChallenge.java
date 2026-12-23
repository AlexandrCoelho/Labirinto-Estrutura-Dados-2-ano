package domain.enigma;

import utilitiesImpl.adt.listas.UnorderedListADT;

import java.util.Iterator;

/**
 * Represents a challenge within the game domain.
 */
public class EnigmaChallenge {
    private final String id;

    private final String answer;
    private final String question;

    private final UnorderedListADT<String> options;

    /**
     * Constructs a new EnigmaChallenge instance.
     *
     * @param id       The unique identifier for this enigma.
     * @param question The text of the riddle or question to be presented to the player.
     * @param options  A list containing the possible answer choices.
     * @param answer   The string representing the strictly correct solution.
     */
    public EnigmaChallenge(String id, String question, UnorderedListADT<String> options, String answer) {
        this.id = id;
        this.answer = answer;
        this.question = question;

        this.options = options;
    }

    /**
     * Retrieves the unique ID of the enigma.
     *
     * @return The ID string.
     */
    public String getId() {
        return this.id;
    }

    /**
     * Retrieves the question text of the enigma.
     *
     * @return The question string.
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Provides an iterator over the available options for this enigma.
     *
     * @return An Iterator of strings representing the answer options.
     */
    public Iterator<String> getEnigmaOptions() {
        return options.iterator();
    }

    /**
     * Retrieves the correct answer to the enigma.
     *
     * @return The correct answer string.
     */
    public String getAnswer() {
        return answer;
    }
}