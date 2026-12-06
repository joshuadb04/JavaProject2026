package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

import java.io.IOException;

public class SettingsController {

    @FXML
    private TextField durationField;

    @FXML
    private Slider arrivalRateSlider;

    @FXML
    private TextField cashierCountField;

    @FXML
    private ComboBox<String> distributionComboBox;

    @FXML
    private TextField averageServiceTimeField;

    @FXML
    private TextField serviceTimeVariationField;

    @FXML
    public void initialize() {
        distributionComboBox.getItems().addAll(
                "Normal",
                "Exponential",
                "Uniform"
        );
    }

    @FXML
    private void startSimulation(ActionEvent event) throws IOException {

        if (durationField.getText().isEmpty()
                || cashierCountField.getText().isEmpty()
                || distributionComboBox.getValue() == null
                || averageServiceTimeField.getText().isEmpty()
                || serviceTimeVariationField.getText().isEmpty()) {

            showError("Please fill in all settings.");
            return;
        }

        try {
            double duration = Double.parseDouble(durationField.getText());
            int cashiers = Integer.parseInt(cashierCountField.getText());
            double averageTime = Double.parseDouble(averageServiceTimeField.getText());
            double variation = Double.parseDouble(serviceTimeVariationField.getText());

            double arrivalRate = arrivalRateSlider.getValue();

            if (duration <= 0 || cashiers <= 0
                    || averageTime <= 0 || variation < 0
                    || arrivalRate <= 0
                    || (distributionComboBox.getValue().equals("Normal") && variation <= 0)
                    || (distributionComboBox.getValue().equals("Uniform") && variation <= 0)) {

                showError("Please enter positive values. Variation can be zero.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/simulator_view.fxml")
            );

            Parent root = loader.load();

            Controller simulationController = loader.getController();

            simulationController.setSimulationSettings(
                    duration,
                    arrivalRate,
                    cashiers,
                    distributionComboBox.getValue(),
                    averageTime,
                    variation
            );


            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Supermarket Simulation");
            stage.show();

            simulationController.startSimulation();

        } catch (NumberFormatException e) {
            showError("Please enter valid numbers in all fields.");
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Settings");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
