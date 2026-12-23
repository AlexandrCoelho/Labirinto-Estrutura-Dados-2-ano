package dataio.importer;

import ui.consola.IGameUI;
import utilitiesImpl.adt.listas.UnorderedListADT;
import utilitiesImpl.arraylists.ArrayUnorderedList;

import java.util.Iterator;
import java.util.Scanner;

/**
 * Implementation of {@link IDataHuman} designated for manual user interaction.
 */
public class ImporterManual implements IDataHuman {

    private final Scanner scanner;
    private final IGameUI gameTV;

    /**
     * Constructs a new manual importer.
     *
     * @param scanner The  Scanner instance connected to the input stream.
     * @param gameTV  The {@link GameTV} instance used for displaying prompts and messages to the user.
     */
    public ImporterManual(Scanner scanner, IGameUI gameTV) {
        this.scanner = scanner;
        this.gameTV = gameTV;
    }

    /**
     * Displays a message and waits for the user to input a text string.
     *
     * @param msg The prompt message to display.
     * @return The text entered by the user.
     */
    public String getString(String msg) {
        this.gameTV.printMessage(msg);
        return scanner.nextLine().trim();
    }

    /**
     * Displays a message and safely requests an integer number from the user.
     *
     * @param message The prompt message to display.
     * @return A valid integer provided by the user.
     */
    public int getNumber(String message) {
        while (true) {
            try {
                String string = getString(message);
                return Integer.parseInt(string);

            } catch (NumberFormatException e) {
                this.gameTV.printMessage("Choose a valid NUMBER!");
            }
        }
    }

    /**
     * Displays an array of options as a numbered menu and asks the user to choose one.
     *
     * @param <T> The type of objects in the array.
     * @param msg The header message for the menu.
     * @param options The array of options to choose from.
     * @return The specific object selected by the user.
     */
    public <T> T getIdArray(String msg, T[] options) {
        this.gameTV.printMessage(msg);

        for (int i = 0; i < options.length; i++) {
            this.gameTV.printMessage((i + 1) + " || " + options[i]);
        }

        while (true) {
            int choice = this.getNumber("Choose (1-" + options.length + "): ");

            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }

            this.gameTV.printMessage("Wrong choice");
        }
    }

    /**
     * Displays items from an iterator as a numbered menu and asks the user to choose one.
     *
     * @param <T>     The type of objects provided by the iterator.
     * @param message The header message for the menu.
     * @param options The Iterator containing the options.
     * @return The selected object, or null .
     */
    public <T> T getIdOptions(String message, Iterator<T> options) {
        this.gameTV.printMessage(message);

        UnorderedListADT<T> myList = new ArrayUnorderedList<>();

        while (options.hasNext()) {
            myList.addToRear(options.next());
        }

        Iterator<T> it = myList.iterator();

        int i = 1;
        while (it.hasNext()) {
            T tmp = it.next();

            this.gameTV.printMessage(i + " || " + tmp.toString());
            i++;
        }

        int size = myList.size();
        int choice;
        while (true) {
            choice = this.getNumber("Choose (1-" + size + "): ");

            if (choice >= 1 && choice <= size) {
                break;
            }

            this.gameTV.printMessage("Try an actual number!");
        }

        Iterator<T> finalIterator = myList.iterator();
        int index = 1;

        while (finalIterator.hasNext()) {
            T tmp = finalIterator.next();

            if (index == choice) {
                return tmp;
            }

            index++;
        }

        return null;
    }


}