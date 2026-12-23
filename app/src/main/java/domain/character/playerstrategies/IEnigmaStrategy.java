package domain.character.playerstrategies;


import domain.enigma.EnigmaChallenge;

/**
 * Interface defining the strategy for solving enigmas.
 */
public interface IEnigmaStrategy {

    /**
     * Determines the answer to be given for a specific enigma.
     *
     * @param question The text of the enigma question.
     * @param options  The {@link EnigmaChallenge} object containing the available answer options.
     * @return A String containing the selected answer.
     */
    String answerEnigma(String question, EnigmaChallenge options);
}