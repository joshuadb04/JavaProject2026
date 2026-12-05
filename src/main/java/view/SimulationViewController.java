package view;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import javafx.scene.shape.Circle;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;

import model.SettingsFile;
import controller.Controller;

import java.io.IOException;


public class SimulationViewController {

    @FXML private TextField cashierInput;
    @FXML private TextField durationInput;
    @FXML private Slider arrivalRateSlider;
    @FXML private Slider simulationSpeedSlider;

    @FXML private Pane cashierContainer;
    @FXML private Pane supermarketPane;

    @FXML private Label customersArrivedLabel;
    @FXML private Label customersDepartedLabel;
    @FXML private Label customersInsideLabel;
    @FXML private Label customersWaitingLabel;
    @FXML private Label customersCheckingOutLabel;
    @FXML private Label averageTimeLabel;

    @FXML private Label produceCountLabel;
    @FXML private Label bakeryCountLabel;
    @FXML private Label deliCountLabel;
    @FXML private Label queueCountLabel;
    @FXML private Label cashierCountLabel;

    private Circle customerDot;

    private Controller controller = new Controller();

    //CASHIER RECTANGLE CREATION SECTION
    private void createCashiers(int numberOfCashiers) {
        cashierContainer.getChildren().clear();

        double cashierWidth = 40;
        double spacing = 10;

        double totalWidth = numberOfCashiers * cashierWidth
                + (numberOfCashiers - 1) * spacing;

        double startX = (cashierContainer.getWidth() - totalWidth) / 2;

        for (int i = 0; i < numberOfCashiers; i++) {
            Rectangle cashier = new Rectangle(cashierWidth, 30);
            cashier.setFill(javafx.scene.paint.Color.DODGERBLUE);
            cashier.setStroke(javafx.scene.paint.Color.BLACK);
            cashier.setStrokeType(javafx.scene.shape.StrokeType.INSIDE);

            cashier.setLayoutX(startX + i * (cashierWidth + spacing));
            cashier.setLayoutY(0);

            cashierContainer.getChildren().add(cashier);
        }
    }

    // CUSTOMER ANIMATION SECTION
    public void animateCustomerFromEntrance(String department) {

        Circle dot = new Circle(5, javafx.scene.paint.Color.RED);

        // Starting position: below the Entrance.
        dot.setLayoutX(461);
        dot.setLayoutY(130);

        // Add at index 0 so the dot appears BEHIND the rectangles.
        supermarketPane.getChildren().add(0, dot);

        double destinationX;

        switch (department) {
            case "Produce":
                destinationX = 331;
                break;

            case "Bakery":
                destinationX = 461;
                break;

            case "Deli":
                destinationX = 591;
                break;

            default:
                supermarketPane.getChildren().remove(dot);
                return;
        }

        TranslateTransition animation =
                new TranslateTransition(Duration.seconds(1), dot);

        animation.setToX(destinationX - 461);
        animation.setToY(79);

        animation.setOnFinished(event ->
                supermarketPane.getChildren().remove(dot)
        );

        animation.play();
    }

    // SIMULATION UPDATE SECTION
    public void updateSimulation(
            double time,
            int produce,
            int bakery,
            int deli,
            int waiting,
            int checkingOut,
            int arrived,
            int departed,
            int inside,
            double averageTime) {

        // Statistics panel
        customersArrivedLabel.setText(String.valueOf(arrived));
        customersDepartedLabel.setText(String.valueOf(departed));
        customersInsideLabel.setText(String.valueOf(inside));
        customersWaitingLabel.setText(String.valueOf(waiting));
        customersCheckingOutLabel.setText(String.valueOf(checkingOut));
        averageTimeLabel.setText(String.format("%.2f", averageTime));

        // Supermarket layout boxes
        produceCountLabel.setText(String.valueOf(produce));
        bakeryCountLabel.setText(String.valueOf(bakery));
        deliCountLabel.setText(String.valueOf(deli));
        queueCountLabel.setText(String.valueOf(waiting));
        cashierCountLabel.setText(String.valueOf(checkingOut));
    }

    // FXML HANDLER SECTION
    @FXML
    public void initialize() {
        controller.setView(this);

        try {
            double[] settings = SettingsFile.loadSettings();

            durationInput.setText(String.valueOf(settings[0]));
            arrivalRateSlider.setValue(settings[1]);
            cashierInput.setText(String.valueOf((int) settings[2]));

        } catch (IOException e) {
            System.out.println("Could not load saved settings: " + e.getMessage());
        }
    }

    @FXML
    private void handleStart() {
        try {
            double duration = Double.parseDouble(durationInput.getText());
            double arrivalRate = arrivalRateSlider.getValue();
            int cashiers = Integer.parseInt(cashierInput.getText());

            createCashiers(cashiers);

            SettingsFile.saveSettings(duration, arrivalRate, cashiers);

            controller.startSimulation();

        } catch (NumberFormatException e) {
            System.out.println("Please enter valid settings.");
        } catch (IOException e) {
            System.out.println("Could not save settings: " + e.getMessage());
        }

        System.out.println("START BUTTON CLICKED");
    }

    @FXML
    private void handlePause() {
        controller.pauseSimulation();
    }

    @FXML
    private void handleResume() {
        controller.resumeSimulation();
    }

    @FXML
    private void handleReset() {
        controller.resetSimulation();

        customersArrivedLabel.setText("0");
        customersDepartedLabel.setText("0");
        customersInsideLabel.setText("0");
        customersWaitingLabel.setText("0");
        customersCheckingOutLabel.setText("0");
        averageTimeLabel.setText("0");

        produceCountLabel.setText("0");
        bakeryCountLabel.setText("0");
        deliCountLabel.setText("0");
        queueCountLabel.setText("0");
        cashierCountLabel.setText("0");
        cashierContainer.getChildren().clear();
    }

    @FXML
    private void handleSpeedChange() {
        controller.updateSimulationSpeed(simulationSpeedSlider.getValue());
    }
}