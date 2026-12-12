package model;

/**
 * Represents a customer in the supermarket simulation.
 * Stores customer identification, arrival and departure times,
 * service start time, and selected department.
 */
public class Customer {

    /** Generates unique IDs for customers. */
    private static int nextId = 1;

    /** The unique ID of the customer. */
    private final int id;

    /** The time when the customer enters the supermarket. */
    private final double arrivalTime;

    /** The time when the customer leaves the supermarket. */
    private double departureTime;

    /** The time when the customer starts checkout service. */
    private double serviceStartTime;

    /** The department selected by the customer. */
    private String department;

    /**
     * Creates a new customer with a unique ID and arrival time.
     *
     * @param arrivalTime the time when the customer arrives
     */
    public Customer(double arrivalTime) {
        id = nextId++;
        this.arrivalTime = arrivalTime;
    }

    /**
     * Returns the customer's unique ID.
     *
     * @return the customer ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the customer's arrival time.
     *
     * @return the arrival time
     */
    public double getArrivalTime() {
        return arrivalTime;
    }

    /**
     * Returns the customer's departure time.
     *
     * @return the departure time
     */
    public double getDepartureTime() {
        return departureTime;
    }

    /**
     * Sets the customer's departure time.
     *
     * @param departureTime the time when the customer leaves
     */
    public void setDepartureTime(double departureTime) {
        this.departureTime = departureTime;
    }

    /**
     * Calculates the total time the customer spends in the supermarket.
     *
     * @return the time between arrival and departure
     */
    public double getTimeInShop() {
        return departureTime - arrivalTime;
    }

    /**
     * Returns the time when the customer starts checkout service.
     *
     * @return the service start time
     */
    public double getServiceStartTime() {
        return serviceStartTime;
    }

    /**
     * Sets the time when the customer starts checkout service.
     *
     * @param serviceStartTime the checkout service start time
     */
    public void setServiceStartTime(double serviceStartTime) {
        this.serviceStartTime = serviceStartTime;
    }

    /**
     * Returns the department selected by the customer.
     *
     * @return the selected department
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Sets the department selected by the customer.
     *
     * @param department the selected department
     */
    public void setDepartment(String department) {
        this.department = department;
    }
}