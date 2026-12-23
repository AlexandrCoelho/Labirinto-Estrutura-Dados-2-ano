package dataio.exporter;

public interface IExporter<T> {

    /**
     * Exporta dados do tipo T para um ficheiro.
     *
     * @param data     dados genéricos (ex: JSONObject, String, Map, DTO)
     * @param filename nome do ficheiro final
     */
    void export(T data, String filename);
}
