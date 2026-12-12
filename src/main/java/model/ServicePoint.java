package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a service point in the supermarket, managing customer queues
 * and the cashiers serving customers.
 */
public class ServicePoint {

    /** The name of the service point. */
    private String name;

    /** The number of available cashiers. */
    private int numberOfCashiers;

    /** The queue of customers waiting for service. */
    private Queue<Customer> queue = new LinkedList<>();

    /** The customers currently receiving service. */
    private ArrayList<Customer> customersInService = new ArrayList<>();

    /** Maps each customer in service to their assigned cashier index. */
    private Map<Customer, Integer> assignCashier = new HashMap<>();

    /**
     * Creates a service point with a name and a specified number of cashiers.
     *
     * @param name the name of the service point
     * @param numberOfCashiers the number of available cashiers
     */
    public ServicePoint(String name, int numberOfCashiers) {
        this.name = name;
        this.numberOfCashiers = numberOfCashiers;
    }

    /**
     * Returns the name of the service point.
     *
     * @return the service point name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the number of cashiers.
     *
     * @return the number of cashiers
     */
    public int getNumberOfCashiers() {
        return numberOfCashiers;
    }

    /**
     * Updates the number of cashiers.
     *
     * @param numberOfCashiers the new number of cashiers
     */
    public void setNumberOfCashiers(int numberOfCashiers) {
        this.numberOfCashiers = numberOfCashiers;
    }

    /**
     * Adds a customer to the waiting queue.
     *
     * @param customer the customer to add
     */
    public void addToQueue(Customer customer) {
        queue.add(customer);
    }

    /**
     * Removes and returns the first customer in the waiting queue.
     *
     * @return the next customer, or null if the queue is empty
     */
    public Customer removeFromQueue() {
        return queue.poll();
    }

    /**
     * Returns the number of customers waiting in the queue.
     *
     * @return the queue length
     */
    public int getQueueLength() {
        return queue.size();
    }

    /**
     * Returns the cashier index assigned to a customer.
     *
     * @param customer the customer whose cashier assignment is requested
     * @return the assigned cashier index
     */
    public int getCashierIndex(Customer customer) {
        return assignCashier.get(customer);
    }

    /**
     * Checks whether the waiting queue is empty.
     *
     * @return true if the queue is empty, otherwise false
     */
    public boolean queueIsEmpty() {
        return queue.isEmpty();
    }

    /**
     * Returns the number of cashiers currently serving customers.
     *
     * @return the number of customers in service
     */
    public int servingCashiers() {
        return customersInService.size();
    }

    /**
     * Checks whether at least one cashier is available.
     *
     * @return true if a cashier is available, otherwise false
     */
    public boolean hasFreeCashiers() {
        return servingCashiers() < numberOfCashiers;
    }

    /**
     * Starts service for the next waiting customer if a cashier is available.
     *
     * @return the customer starting service, or null if service cannot start
     */
    public Customer startService() {
        if (queueIsEmpty() || !hasFreeCashiers()) {
            return null;
        }

        Customer customer = removeFromQueue();

        int cashierIndex = 0;

        while (assignCashier.containsValue(cashierIndex)) {
            cashierIndex++;
        }

        assignCashier.put(customer, cashierIndex);
        customersInService.add(customer);

        return customer;
    }

    /**
     * Returns the list of customers currently receiving service.
     *
     * @return the list of customers in service
     */
    public ArrayList<Customer> getCustomersInService() {
        return customersInService;
    }

    /**
     * Ends service for the specified customer and frees their cashier.
     *
     * @param customer the customer whose service has ended
     * @return true if the customer was in service, otherwise false
     */
    public boolean endService(Customer customer) {
        assignCashier.remove(customer);
        return customersInService.remove(customer);
    }
}