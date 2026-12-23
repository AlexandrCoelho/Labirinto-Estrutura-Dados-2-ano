package reports;

import domain.character.Player;
import domain.graph.IRoom;
import dataio.exporter.IExporter;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.util.Iterator;

/**
 * Class responsible for compiling game statistics into a structured JSON report.
 */
public class GameReportGenerator {

    private final IExporter<JSONObject> exporter;
    private final Player winner;

    /**
     * Constructs a new generator for a specific game result.
     *
     * @param exporter The strategy used to persist the JSON object (e.g., to a file).
     * @param winner The {@link Player} instance whose data will be analyzed for the report.
     */
    public GameReportGenerator(IExporter<JSONObject> exporter, Player winner) {
        this.exporter = exporter;
        this.winner = winner;
    }

    /**
     * Generates the report and exports it to the specified file path.
     *
     * @param filename The absolute or relative path where the JSON file should be saved.
     */
    public void export(String filename) {

        JSONObject myJsonReport = new JSONObject();

        myJsonReport.put("winner", winner.getName());

        JSONArray pathArray = new JSONArray();
        for (IRoom room : winner.getFullHistory()) {

            JSONObject roomObject = new JSONObject();
            roomObject.put("id", room.getId());
            roomObject.put("type", room.getType().toString());

            pathArray.add(roomObject);
        }
        myJsonReport.put("path", pathArray);

        JSONArray eventsArray = new JSONArray();
        JSONArray enigmaArray = new JSONArray();
        JSONArray leverArray = new JSONArray();

        int totalActions = 0;

        Iterator<LogsPlayer> iterator = winner.getPersonalLogs();
        while (iterator.hasNext()) {
            LogsPlayer log = iterator.next();

            totalActions++;

            if (log.getAction().equalsIgnoreCase("EVENT")) {
                JSONObject event = new JSONObject();

                event.put("event", log.getDescription());
                event.put("room", log.getFrom());

                eventsArray.add(event);
            }

            if (log.getAction().equals("ENIGMA")) {

                JSONObject enigma = new JSONObject();

                enigma.put("id", log.getDescription());
                enigma.put("success", log.isSuccess());

                enigmaArray.add(enigma);
            }

            if (log.getAction().equalsIgnoreCase("LEVER")) {
                JSONObject lever = new JSONObject();

                lever.put("room", log.getFrom());

                leverArray.add(lever);
            }
        }

        myJsonReport.put("events", eventsArray);
        myJsonReport.put("enigmas", enigmaArray);
        myJsonReport.put("lever", leverArray);
        myJsonReport.put("total_actions", totalActions);

        exporter.export(myJsonReport, filename);
    }
}