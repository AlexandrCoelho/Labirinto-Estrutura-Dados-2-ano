package dataio.exporter;

import org.json.simple.JSONObject;

import java.io.FileWriter;
import java.io.IOException;

/**
 * Implementation of the {@link IExporter} interface dedicated to exporting data in JSON format.
 */
public class JsonExporter implements IExporter<JSONObject> {

    /**
     * Exports the provided JSON data to a specific file.
     *
     * @param data     The JSONObject containing the data to be saved.
     * @param filename The path or name of the file where the JSON will be written .
     */
    @Override
    public void export(JSONObject data, String filename) {

        try (FileWriter file = new FileWriter(filename)) {

            file.write(data.toJSONString());
            file.flush();

        } catch (IOException e) {
            System.err.println("Erro ao exportar JSON: " + e.getMessage());
        }
    }
}
