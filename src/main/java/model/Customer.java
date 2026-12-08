package model;

public class Customer {
    private static int nextId = 1;
    private final int id;
    private final double arrivalTime;
    private double departureTime;
    private double serviceStartTime;

    public Customer(double arrivalTime) {
        id = nextId++;
        this.arrivalTime = arrivalTime;
    }


    public int getId() {
        return id;
    }


    public double getArrivalTime() {
        return arrivalTime;
    }


    public double getDepartureTime() {
        return departureTime;
    }


    public void setDepartureTime(double departureTime) {
        this.departureTime = departureTime;
    }


    public double getTimeInShop() {
        return departureTime - arrivalTime;
    }

    public double getServiceStartTime() {
        return serviceStartTime;
    }

    public void setServiceStartTime(double serviceStartTime) {
        this.serviceStartTime = serviceStartTime;
    }
}
