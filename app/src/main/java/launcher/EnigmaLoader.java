package launcher;

import domain.enigma.EnigmaChallenge;
import domain.enigma.EnigmaManager;
import dataio.parser.IParser;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import dataio.importer.IDataFiles;

/**
 * Class responsible for loading and populating the EnigmaManager from a file.
 */
public class EnigmaLoader {

    private final IDataFiles importer;
    private final IParser<EnigmaChallenge> parser;

    /**
     * Constructs a new EnigmaLoader.
     *
     * @param importer The file reading implementation .
     * @param parser   The parser implementation for individual enigma objects.
     */
    public EnigmaLoader(IDataFiles importer, IParser<EnigmaChallenge> parser) {
        this.importer = importer;
        this.parser = parser;
    }

    /**
     * Loads enigmas from the specified file path and adds them to the EnigmaManager.
     *
     * @param path The path to the JSON file to be loaded.
     * @param manager The EnigmaManager instance where the loaded challenges will be stored.
     * @throws RuntimeException If the file cannot be read, the JSON structure is invalid,
     * or the "enigmas" array is missing.
     */
    public void load(String path, EnigmaManager manager) {
        try {
            String json = importer.getData(path);
            JSONObject root = (JSONObject) new JSONParser().parse(json);

            JSONArray enigmas = (JSONArray) root.get("enigmas");

            for (Object object : enigmas) {
                JSONObject enigmaJson = (JSONObject) object;

                EnigmaChallenge challenge = this.parser.parse(enigmaJson.toJSONString());

                manager.add(challenge);
            }

        } catch (Exception e) {
            throw new RuntimeException("Could not load enigmas", e);
        }
    }
}