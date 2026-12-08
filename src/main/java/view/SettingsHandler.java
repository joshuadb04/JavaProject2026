package view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Slider;
import model.SettingsFile;
import java.io.IOException;

public class SettingsHandler {

    @FXML private TextField durationInput;
    @FXML private TextField cashierInput;
    @FXML private Slider arrivalRateSlider;

    @FXML
    public void initialize() {
        try {
            double[] settings = SettingsFile.loadSettings();

            durationInput.setText(String.valueOf(settings[0]));
            arrivalRateSlider.setValue(settings[1]);
            cashierInput.setText(String.valueOf((int) settings[2]));

        } catch (IOException e) {
            durationInput.setText("10");
            arrivalRateSlider.setValue(1.0);
            cashierInput.setText("2");
        }
    }

    @FXML
    private void handleStart() {
        try {
            double duration = Double.parseDouble(durationInput.getText());
            double arrivalRate = arrivalRateSlider.getValue();
            int cashiers = Integer.parseInt(cashierInput.getText());

            if (duration <= 0 || cashiers <= 0) {
                System.out.println("Duration and cashier count must be positive.");
                return;
            }

            SettingsFile.saveSettings(duration, arrivalRate, cashiers);
            SimulationApplication.showSimulationScene();

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid settings.");
        } catch (IOException e) {
            System.out.println("Could not save settings: " + e.getMessage());
        }
    }
}