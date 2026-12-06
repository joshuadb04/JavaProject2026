package controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;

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

    public Controller() {
    }

    @FXML
    public void initialize() {
        speedSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.doubleValue() > oldValue.doubleValue()) {
                increaseSpeed();
            } else if (newValue.doubleValue() < oldValue.doubleValue()) {
                decreaseSpeed();
            }
        });

        arrivalRateSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            updateArrivalRate(newValue.doubleValue());
        });
    }

    @Override
    public void startSimulation() {
        //to be implemented later
    }

    @Override
    public void pauseSimulation() {
        //to be implemented later
    }

    @Override
    public void resumeSimulation() {
        //to be implemented later
    }

    @Override
    public void resetSimulation() {
        //to be implemented later
    }

    @Override
    public void increaseSpeed() {
        //to be implemented later
    }

    @Override
    public void decreaseSpeed() {
        //to be implemented later
    }

    @Override
    public void updateArrivalRate(double arrivalRate) {
        //to be implemented later
    }

    @Override
    public void showEndTime(double time) {
        //to be implemented later
    }

    @Override
    public void visualiseCustomer() {
        //to be implemented later
    }

    @Override
    public void updateSimulationTime(double time) {
        //to be implemented later
    }
}

