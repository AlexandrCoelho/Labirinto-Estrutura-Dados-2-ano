package domain.character.playerstrategies;


import domain.enigma.EnigmaChallenge;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import java.util.Iterator;
import java.util.Random;

/**
 * Implementação de uma estratégia de resolução de enigmas para o Bot.
 */
public class BotEnigmaStrategy implements IEnigmaStrategy {

    private final Random random = new Random();

    /**
     * Resolve o enigma escolhendo uma opção aleatória entre as disponíveis.
     *
     * @param question A pergunta do enigma.
     * @param enigma   O objeto {@link EnigmaChallenge} que contém as opções de resposta.
     * @return Uma {@code String} com a resposta escolhida, ou {@code null} se não existirem opções.
     */
    @Override
    public String answerEnigma(String question, EnigmaChallenge enigma) {

        UnorderedListADT<String> optionsList = new ArrayUnorderedList<>();
        Iterator<String> iterator = enigma.getEnigmaOptions();

        while (iterator.hasNext()) {
            String tmp = iterator.next();
            optionsList.addToRear(tmp);
        }

        if (optionsList.isEmpty()) {
            return null;
        }

        int target = random.nextInt(optionsList.size());

        int answer = 0;

        for (String options : optionsList) {
            if (answer == target) {
                return options;
            }

            answer++;
        }

        return null;
    }

}
