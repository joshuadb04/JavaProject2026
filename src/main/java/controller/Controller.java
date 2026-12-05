package controller;

import model.MyEngine;

public class Controller implements IControllerVtoM, IControllerMtoV {

    private MyEngine engine;

    public Controller() {
    }

    @Override
    public void startSimulation() {
        engine = new MyEngine(this, 20, 1.0, 2);
        engine.setSpeed(1.0);
        engine.start();
    }

    @Override
    public void pauseSimulation() {
    }

    @Override
    public void resumeSimulation() {
    }

    @Override
    public void resetSimulation() {
    }

    @Override
    public void increaseSpeed() {
    }

    @Override
    public void decreaseSpeed() {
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
    }
}
