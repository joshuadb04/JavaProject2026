package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Handles loading and saving simulation settings in a CSV file.
 */
public class SettingsFile {

    /** The name of the file used to store simulation settings. */
    private static final String FILE_NAME = "settings.csv";

    /**
     * Loads simulation settings from the CSV file.
     * Skips the header row and reads the values from the next row.
     *
     * @return an array containing simulation duration, arrival rate,
     *         and number of checkout cashiers, in that order
     * @throws IOException if an error occurs while reading the file
     */
    public static double[] loadSettings() throws IOException {

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            // Skip the header row
            reader.readLine();

            // Read the settings row
            String line = reader.readLine();

            String[] values = line.split(",");

            return new double[] {
                    Double.parseDouble(values[0]),
                    Double.parseDouble(values[1]),
                    Double.parseDouble(values[2])
            };
        }
    }

    /**
     * Saves simulation settings to the CSV file.
     *
     * @param simulationDuration the duration of the simulation
     * @param arrivalRate the customer arrival rate
     * @param checkoutCashiers the number of checkout cashiers
     * @throws IOException if an error occurs while writing the file
     */
    public static void saveSettings(
            double simulationDuration,
            double arrivalRate,
            int checkoutCashiers) throws IOException {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            writer.write("simulationDuration,arrivalRate,checkoutCashiers");
            writer.newLine();

            writer.write(
                    simulationDuration + ","
                            + arrivalRate + ","
                            + checkoutCashiers
            );
        }
    }
}