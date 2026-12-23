package dataio.parser.strategies;

import org.json.simple.JSONObject;

/**
 * Defines the contract for parsing strategies that convert JSON data into specific domain objects.
 *
 * @param <T> The type of the domain object that this strategy produces.
 */
public interface IParserStrategies<T> {

    /**
     * Parses the provided JSON object and constructs an instance of the target domain type.
     *
     * @param jsonObject The JSON data source containing the attributes for the object.
     * @return A fully constructed instance of type T.
     */
    T parse(JSONObject jsonObject);
}
