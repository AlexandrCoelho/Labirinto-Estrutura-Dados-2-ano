package dataio.parser;

import domain.enigma.EnigmaChallenge;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

/**
 * Implementation of the generic IParser interface and adapt  for converting JSON data into an  EnigmaChallenge.
 */
public class ParserEnigma implements IParser<EnigmaChallenge> {

    /**
     * Parses a raw JSON to construct a new EnigmaChallenge object.
     *
     * @param jsonText A string containing the JSON representation of the enigma.
     * @return A fully initialized EnigmaChallenge instance.
     */
    @Override
    public EnigmaChallenge parse(String jsonText) {

        try {
            JSONObject json = (JSONObject) new JSONParser().parse(jsonText);

            String id = (String) json.get("id");
            String question = (String) json.get("question");
            String answer = (String) json.get("answer");

            JSONArray options = (JSONArray) json.get("options");

            UnorderedListADT<String> optionsList = new ArrayUnorderedList<>();

            for (Object answers : options) {
                optionsList.addToRear((String) answers);
            }

            return new EnigmaChallenge(id, question, optionsList, answer);

        } catch (Exception e) {
            throw new IllegalStateException("Error parsing enigma JSON", e);
        }
    }
}