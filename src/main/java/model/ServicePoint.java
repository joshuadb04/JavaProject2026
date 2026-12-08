package model;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.HashMap;
import java.util.Map;

public class ServicePoint {
    private String name;
    private int numberOfCashiers;
    private Queue<Customer> queue = new LinkedList<>();
    private ArrayList<Customer> customersInService = new ArrayList<>();
    private Map<Customer, Integer> assignCashier = new HashMap<>();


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

    public int getCashierIndex(Customer customer) {
        return assignCashier.get(customer);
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

    public ArrayList<Customer> getCustomersInService() {
        return customersInService;
    }

    public boolean endService(Customer customer) {
        assignCashier.remove(customer);
        return customersInService.remove(customer);
    }
}
