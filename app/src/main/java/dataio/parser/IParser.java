package dataio.parser;

/**
 * A generic interface defining the contract for parsing external data into domain objects.
 *
 * @param <T> The type of the domain object that will be produced by the parser.
 */
public interface IParser<T> {

    /**
     * Parses the file at the specified path and converts it into a domain object.
     *
     * @param path The absolute or relative file path to the data source.
     * @return A fully constructed instance of type {@code T} representing the parsed data.
     */
    T parse(String path);
}
