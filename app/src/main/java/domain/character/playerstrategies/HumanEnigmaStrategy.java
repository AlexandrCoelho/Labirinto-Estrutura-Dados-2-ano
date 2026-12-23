package domain.character.playerstrategies;

import dataio.importer.IDataHuman;
import domain.enigma.EnigmaChallenge;

import java.util.Iterator;

/**
 * Implementation of the enigma solving strategy intended for human players.
 */
public class HumanEnigmaStrategy implements IEnigmaStrategy {

    private final IDataHuman importer;

    /**
     * Constructs the human enigma strategy.
     *
     * @param answer The {@link IDataHuman} instance responsible for interaction and reading user input.
     */
    public HumanEnigmaStrategy(IDataHuman answer) {
        this.importer = answer;
    }

    /**
     * Requests the user to choose an answer for the enigma.
     *
     * @param question The enigma question.
     * @param enigma   The {@link EnigmaChallenge} object containing the answer options.
     * @return The String of the chosen option if valid, or null otherwise.
     */
    @Override
    public String answerEnigma(String question, EnigmaChallenge enigma) {

        String choice = importer.getIdOptions("Choose an option:", enigma.getEnigmaOptions());

        Iterator<String> iterator = enigma.getEnigmaOptions();
        while (iterator.hasNext()) {
            String option = iterator.next();

            if (option.equals(choice)) {
                return option;
            }
        }

        return null;
    }

}
