package controller;

public interface IControllerVtoM {

    void startSimulation();

    void pauseSimulation();

    void resumeSimulation();

    void resetSimulation();

    void updateSimulationSpeed(double speed);

    void updateArrivalRate(double arrivalRate);
}