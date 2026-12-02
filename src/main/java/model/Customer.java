package model;

//These 2 are new.
import java.util.LinkedList;
import java.util.Queue;

public class Customer {
    private static int nextId = 1;
    private final int id;
    private final double arrivalTime;
    private double departureTime;

    //The following fields are new as well.
    private Queue<ServicePoint> route = new LinkedList<>();
    private ServicePoint currentServicePoint;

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

    // The followings are also the new methods.
    public Queue<ServicePoint> getRoute() {
        return route;
    }

    public ServicePoint getCurrentServicePoint() {
        return currentServicePoint;
    }


    public void setCurrentServicePoint(ServicePoint currentServicePoint) {
        this.currentServicePoint = currentServicePoint;
    }
}
