package dataio.importer;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/**
 * A concrete implementation of {@link IDataFiles} responsible for reading raw text data from the file system.
 */
public class ImporterJson implements IDataFiles {

    /**
     * Reads the entire content of the specified file into a String.
     *
     * @param filepath The absolute or relative path to the file to be read.
     * @return A String containing the complete content of the file.
     * @throws IllegalArgumentException If the file does not exist, lacks read permissions, or is empty.
     * @throws IllegalStateException    If a low-level {@link IOException} occurs during the read operation .
     */
    @Override
    public String getData(String filepath) {

        File file = new File(filepath);

        if (!file.exists()) {
            throw new IllegalArgumentException("No such file at: " + filepath);
        }

        if (!file.canRead()) {
            throw new IllegalArgumentException("Missing read permission: " + filepath);
        }

        if (file.length() == 0) {
            throw new IllegalArgumentException("Empty file: " + filepath);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            StringBuilder stringBuilder = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }

            return stringBuilder.toString();

        } catch (IOException e) {
            throw new IllegalStateException("Could not read file: " + filepath, e);
        }
    }
}
