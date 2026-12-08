package controller;

import model.MyEngine;
import model.SettingsFile;
import java.io.IOException;
import javafx.application.Platform;
import view.SimulatorHanlder;


public class Controller implements IControllerVtoM, IControllerMtoV {

    private MyEngine engine;
    private SimulatorHanlder view;

    public Controller() {
    }

    public void setView(SimulatorHanlder view) {
        this.view = view;
    }

    @Override
    public void animateCustomerArrival(String department) {
        if (view != null) {
            Platform.runLater(() -> view.animateCustomerFromEntrance(department));
        }
    }

    @Override
    public void animateCustomerToQueue(String department) {
        if (view != null) {
            Platform.runLater(() -> view.animateCustomerToQueue(department)
            );
        }
    }

    @Override
    public void animateCustomerToCashier(int cashierIndex) {
        if (view != null) {
            Platform.runLater(() -> view.animateCustomerToCashier(cashierIndex)
            );
        }
    }

    @Override
    public void animateCustomerToExit() {
        if (view != null) {
            Platform.runLater(() -> view.animateCustomerToExit()
            );
        }
    }

    @Override
    public void startSimulation() {

        try {
            double[] settings = SettingsFile.loadSettings();

            double simulationDuration = settings[0];
            double arrivalRate = settings[1];
            int checkoutCashiers = (int) settings[2];

            // Save the settings being used
            SettingsFile.saveSettings(
                    simulationDuration,
                    arrivalRate,
                    checkoutCashiers
            );

            engine = new MyEngine(
                    this,
                    simulationDuration,
                    arrivalRate,
                    checkoutCashiers
            );

            engine.setSpeed(1.0);
            System.out.println("ENGINE STARTING");
            engine.start();
            System.out.println("ENGINE THREAD STARTED");

        } catch (IOException e) {
            System.out.println("No saved settings found. " +
                    "Please enter settings first.");
        }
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
            engine = null;
        }

        System.out.println("Simulation reset. Press Start to begin again.");
    }

    @Override
    public void updateSimulationSpeed(double speed) {
        if (engine != null) {
            engine.setSpeed(speed);
        }
    }

    @Override
    public void updateArrivalRate(double arrivalRate) {
    }

    @Override
    public void showEndTime(double time) {
        System.out.println("Simulation ended at: " + time);
    }

    @Override
    public void visualiseCustomer() {
        // Terminal testing only.
    }

    @Override
    public void updateSimulationTime(double time) {
        if (view != null) {
            Platform.runLater(() -> view.updateSimulationTime(time));
        }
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

        if (view != null) {
            Platform.runLater(() -> view.updateSimulation(
                    time, produce, bakery, deli,
                    waiting, checkingOut, arrived,
                    departed, inside, averageTime
            ));
        }
    }
}