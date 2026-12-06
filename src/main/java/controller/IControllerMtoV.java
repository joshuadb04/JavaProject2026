package controller;

public interface IControllerMtoV {

    void showEndTime(double time);

    void visualiseCustomer();

    void updateSimulationTime(double time);

    void animateCustomerArrival(String department);

    void updateSimulation(
            double time,
            int produce,
            int bakery,
            int deli,
            int waiting,
            int checkingOut,
            int arrived,
            int departed,
            int inside,
            double averageTime
    );
}