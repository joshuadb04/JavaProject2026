package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class ServicePoint {
    private String name;
    private int numberOfCashiers;
    private Queue<Customer> queue = new LinkedList<>();
    private ArrayList<Customer> customersInService = new ArrayList<>();


    public ServicePoint(String name, int numberOfCashiers) {
        this.name = name;
        this.numberOfCashiers = numberOfCashiers;
    }


    public String getName() {
        return name;
    }


    public int getNumberOfCashiers() {
        return numberOfCashiers;
    }


    public void setNumberOfCashiers(int numberOfCashiers) {
        this.numberOfCashiers = numberOfCashiers;
    }


    public void addToQueue(Customer customer) {
        queue.add(customer);
    }


    public Customer removeFromQueue() {
        return queue.poll();
    }

    public int getQueueLength() {
        return queue.size();
    }

    public boolean queueIsEmpty() {
        return queue.isEmpty();
    }

    public int servingCashiers() {
        return customersInService.size();
    }

    public boolean hasFreeCashiers() {
        return servingCashiers() < numberOfCashiers;
    }

    public Customer startService() {
        if (queueIsEmpty()) {
            return null;
        }
        if (!hasFreeCashiers()) {
            return null;
        }

        Customer customer = removeFromQueue();
        customersInService.add(customer);
        return customer;
    }

    public ArrayList<Customer> getCustomersInService() {
        return customersInService;
    }

    public boolean endService(Customer customer) {
        return customersInService.remove(customer);
    }
}
