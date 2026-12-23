package dataio.importer;

import java.util.Iterator;

/**
 * Interface defining the contract for human user interaction.
 */
public interface IDataHuman {

    /**
     * Prompts the user for a text string.
     *
     * @param msg The message to display to the user.
     * @return The string entered by the user.
     */
    String getString(String msg);

    /**
     * Prompts the user for a numeric integer value.
     *
     * @param prompt The message to display to the user.
     * @return The integer entered by the user.
     */
    int getNumber(String prompt);

    /**
     * Prompts the user to select an item from an array of options.
     *
     * @param message The message to display before the options.
     * @param options The array containing the available choices.
     * @return The specific object selected by the user.
     */
    <T> T getIdArray(String message, T[] options);

    /**
     * Prompts the user to select an item from an iterator of options.
     *
     * @param message The message to display before the options.
     * @param options The iterator containing the available choices.
     * @return The specific object selected by the user.
     */
    <T> T getIdOptions(String message, Iterator<T> options);
}
