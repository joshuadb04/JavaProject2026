package controller;

public interface IControllerVtoM {

    void startSimulation();

    void pauseSimulation();

    void resumeSimulation();

    void resetSimulation();

    void increaseSpeed();

    void decreaseSpeed();

    void updateArrivalRate(double arrivalRate);
}