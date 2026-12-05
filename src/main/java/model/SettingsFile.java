package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SettingsFile {

    private static final String FILE_NAME = "settings.csv";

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