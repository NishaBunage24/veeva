
package utils;

import java.io.*;
import java.util.List;

public class FileUtil {
    /**
     * Reads the content of a file and returns it as a List of Strings, where each line is an element in the list.
     *
     * @param filename the name of the file to read
     */
    public static void writeToFile(List<String> data, String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (String line : data) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing to file: " + filename + " - " + e.getMessage() + e.getCause());
            e.printStackTrace();
        }
    }
}
