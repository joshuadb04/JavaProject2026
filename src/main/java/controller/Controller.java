package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import model.MyEngine;
import javafx.application.Platform;
import javafx.scene.control.Label;
import java.util.Locale;
import javafx.animation.TranslateTransition;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

public class Controller implements IControllerVtoM, IControllerMtoV {

    @FXML
    private Button pauseButton;

    @FXML
    private Button resumeButton;

    @FXML
    private Button resetButton;

    @FXML
    private Slider speedSlider;

    @FXML
    private Slider arrivalRateSlider;

    @FXML
    private Label customersServedLabel;

    @FXML
    private Label averageQueueLengthLabel;

    @FXML
    private Label averageWaitingTimeLabel;

    @FXML
    private Label customersInsideLabel;

    @FXML
    private Pane supermarketPane;

    @FXML
    private Pane cashierContainer;

    private MyEngine engine;

    private double simulationDuration;
    private double arrivalRate;
    private int cashierCount;

    private String distributionType;
    private double averageServiceTime;
    private double serviceTimeVariation;

    @FXML
    private void handlePause() {
        pauseSimulation();
    }

    @FXML
    private void handleResume() {
        resumeSimulation();
    }

    @FXML
    private void handleReset() {
        resetSimulation();
    }

    @FXML
    public void initialize() {

        speedSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            updateSimulationSpeed(newValue.doubleValue());
        });

        arrivalRateSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            updateArrivalRate(newValue.doubleValue());
        });
    }

    public void setSimulationSettings(
            double duration,
            double arrivalRate,
            int cashiers,
            String distributionType,
            double averageServiceTime,
            double serviceTimeVariation) {

        this.simulationDuration = duration;
        this.arrivalRate = arrivalRate;
        this.cashierCount = cashiers;

        this.distributionType = distributionType;
        this.averageServiceTime = averageServiceTime;
        this.serviceTimeVariation = serviceTimeVariation;

        arrivalRateSlider.setValue(arrivalRate);

        cashierContainer.getChildren().clear();

        for (int i = 0; i < cashiers; i++) {

            Rectangle cashier = new Rectangle(30, 25);
            cashier.setFill(javafx.scene.paint.Color.LIGHTGREEN);
            cashier.setStroke(javafx.scene.paint.Color.BLACK);

            cashier.setLayoutX((i % 5) * 45);
            cashier.setLayoutY((i / 5) * 40);

            Label cashierLabel = new Label("C" + (i + 1));
            cashierLabel.setLayoutX((i % 5) * 45 + 5);
            cashierLabel.setLayoutY((i / 5) * 40 + 5);

            cashierContainer.getChildren().addAll(cashier, cashierLabel);
        }

        cashierContainer.setPrefHeight(
                Math.max(45, ((cashiers + 4) / 5) * 40)
        );
    }

    @Override
    public void startSimulation() {
        engine = new MyEngine(
                this,
                simulationDuration,
                arrivalRate,
                cashierCount,
                distributionType,
                averageServiceTime,
                serviceTimeVariation
        );

        engine.start();
    }

    @Override
    public void pauseSimulation() {
        if (engine != null) {
            engine.pauseEngine();
        }
    }

    @Override
    public void resumeSimulation() {
        if (engine != null) {
            engine.resumeEngine();
        }
    }

    @Override
    public void resetSimulation() {

        if (engine != null) {
            engine.stopEngine();
        }

        startSimulation();
    }

    @Override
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

        Platform.runLater(() -> {
            customersServedLabel.setText("Customers Served: " + departed);

            averageQueueLengthLabel.setText("Checkout Queue: " + waiting);

            averageWaitingTimeLabel.setText(
                    String.format(Locale.US, "Average Time in Shop: %.2f min", averageTime)
            );

            customersInsideLabel.setText("Customers Inside: " + inside);
        });
    }

    @Override
    public void updateSimulationSpeed(double speed) {
        if (engine != null) {
            engine.setSpeed(speed);
        }
    }

    @Override
    public void updateArrivalRate(double arrivalRate) {

        if (arrivalRate > 0) {
            this.arrivalRate = arrivalRate;

            if (engine != null) {
                engine.setArrivalRate(arrivalRate);
            }
        }
    }

    @Override
    public void showEndTime(double time) {
        //connect the end-time display later.
    }

    @Override
    public void visualiseCustomer() {
        //connect customer visualisation later.
    }

    @Override
    public void updateSimulationTime(double time) {
        //connect the simulation-time display later.
    }

    @Override
    public void animateCustomerArrival(String department) {

        Platform.runLater(() -> {

            Circle customer = new Circle(8);
            customer.setFill(javafx.scene.paint.Color.RED);
            customer.setStroke(javafx.scene.paint.Color.BLACK);

            customer.setCenterX(130);
            customer.setCenterY(285);

            supermarketPane.getChildren().add(customer);

            double targetX = 300;
            double targetY = 130;

            switch (department) {
                case "Produce":
                    targetX = 146;
                    break;

                case "Bakery":
                    targetX = 396;
                    break;

                case "Deli":
                    targetX = 270;
                    break;
            }

            TranslateTransition animation =
                    new TranslateTransition(Duration.seconds(2), customer);

            animation.setToX(targetX - 130);
            animation.setToY(targetY - 285);

            animation.setOnFinished(event ->
                    supermarketPane.getChildren().remove(customer)
            );

            animation.play();
        });
    }


}

