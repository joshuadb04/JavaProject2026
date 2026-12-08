package model;

import controller.IControllerMtoV;
import eduni.distributions.Normal;

public class MyEngine extends Engine {

    private double arrivalRate;
    private int checkoutCashiers;

    private ArrivalProcess arrivalProcess;

    private Normal produceTime;
    private Normal bakeryTime;
    private Normal deliTime;
    private Normal checkoutTime;

    private ServicePoint checkout;

    private int totalArrivals = 0;
    private int totalDepartures = 0;
    private double totalTimeInShop = 0;

    private int produceCustomers = 0;
    private int bakeryCustomers = 0;
    private int deliCustomers = 0;

    public MyEngine(IControllerMtoV controller,
                    double simulationTime,
                    double arrivalRate,
                    int checkoutCashiers) {

        super(controller);

        if (arrivalRate <= 0 || checkoutCashiers <= 0) {
            throw new IllegalArgumentException("Invalid simulation settings.");
        }

        this.arrivalRate = arrivalRate;
        this.checkoutCashiers = checkoutCashiers;

        setSimulationTime(simulationTime);
    }

    @Override
    protected void initialization() {

        clock.setTime(0);

        // Only checkout is a ServicePoint.
        checkout = new ServicePoint("Checkout", checkoutCashiers);
        servicePoints = new ServicePoint[]{checkout};

        // Customer arrivals.
        arrivalProcess = new ArrivalProcess(
                EventType.ARRIVAL,
                1.0 / arrivalRate
        );

        // Shopping and checkout time distributions.
        produceTime = new Normal(4, 1);
        bakeryTime = new Normal(3, 1);
        deliTime = new Normal(5, 1);
        checkoutTime = new Normal(2, 0.25);

        arrivalProcess.generateArrival(clock.getTime(), eventList);

        System.out.println("ENGINE INITIALIZATION COMPLETE");
    }

    @Override
    protected void runEvent(Event event) {

        switch (event.getEventType()) {

            case ARRIVAL:
                handleArrival();
                break;

            case END_SERVICE:
                handleEndService(event);
                break;

            case DEPARTURE:
                handleDeparture(event);
                break;

            default:
                break;
        }

        controller.updateSimulationTime(clock.getTime());
    }

    private void handleArrival() {

        Customer customer = new Customer(clock.getTime());
        totalArrivals++;

        // Randomly select a department.
        int department = (int) (Math.random() * 3);

        Normal distribution;
        String departmentName;

        switch (department) {
            case 0:
                distribution = produceTime;
                departmentName = "Produce";
                break;

            case 1:
                distribution = bakeryTime;
                departmentName = "Bakery";
                break;

            default:
                distribution = deliTime;
                departmentName = "Deli";
                break;
        }

        // Remember the customer's department.
        customer.setDepartment(departmentName);

        // Increase the customer count in that department.
        switch (departmentName) {
            case "Produce":
                produceCustomers++;
                break;
            case "Bakery":
                bakeryCustomers++;
                break;
            case "Deli":
                deliCustomers++;
                break;
        }

        // Generate the customer's shopping duration.
        double shoppingDuration = generatePositiveTime(distribution);

        // Schedule when the customer finishes shopping.
        Event shoppingFinished = new Event(
                clock.getTime() + shoppingDuration,
                EventType.END_SERVICE,
                customer,
                null
        );

        eventList.addEvent(shoppingFinished);

        System.out.println(
                "Time: " + clock.getTime()
                        + " | Customer " + customer.getId()
                        + " arrived and went to " + departmentName
        );

        // Schedule the next arrival.
        arrivalProcess.generateArrival(clock.getTime(), eventList);

        controller.animateCustomerArrival(departmentName);

        sendSimulationUpdate();
    }

    private void handleEndService(Event event) {

        Customer customer = event.getCustomer();

        // Customer finished shopping.
        if (event.getServicePoint() == null) {

            switch (customer.getDepartment()) {
                case "Produce":
                    produceCustomers--;
                    break;
                case "Bakery":
                    bakeryCustomers--;
                    break;
                case "Deli":
                    deliCustomers--;
                    break;
            }

            System.out.println(
                    "Time: " + clock.getTime()
                            + " | Customer " + customer.getId()
                            + " finished shopping and joined checkout queue"
            );

            checkout.addToQueue(customer);
            controller.animateCustomerToQueue(customer.getDepartment());

        } else {

            // Customer finished checkout.
            checkout.endService(customer);

            eventList.addEvent(new Event(
                    clock.getTime(),
                    EventType.DEPARTURE,
                    customer,
                    checkout
            ));
        }

        sendSimulationUpdate();
    }

    @Override
    protected void beginService(Customer customer, ServicePoint point) {

        if (customer == null) {
            return;
        }

        customer.setServiceStartTime(clock.getTime());

        double duration = generatePositiveTime(checkoutTime);

        eventList.addEvent(new Event(
                clock.getTime() + duration,
                EventType.END_SERVICE,
                customer,
                point
        ));
        int cashierIndex = point.getCashierIndex(customer);
        controller.animateCustomerToCashier(cashierIndex);

        System.out.println(
                "Time: " + clock.getTime()
                        + " | Customer " + customer.getId()
                        + " started checkout"
        );

        sendSimulationUpdate();
    }

    private double generatePositiveTime(Normal distribution) {

        double duration;

        do {
            duration = distribution.sample();
        } while (duration <= 0);

        return duration;
    }

    private void handleDeparture(Event event) {

        Customer customer = event.getCustomer();

        customer.setDepartureTime(clock.getTime());
        controller.animateCustomerToExit();

        totalDepartures++;
        totalTimeInShop += customer.getTimeInShop();

        System.out.println(
                "Time: " + clock.getTime()
                        + " | Customer " + customer.getId()
                        + " left the supermarket"
        );

        sendSimulationUpdate();
    }

    @Override
    protected void results() {

        System.out.println("\n===== SUPERMARKET RESULTS =====");

        System.out.println("Simulation time: " + clock.getTime());
        System.out.println("Customers arrived: " + totalArrivals);
        System.out.println("Customers departed: " + totalDepartures);
        System.out.println("Customers still inside: "
                + (totalArrivals - totalDepartures));

        System.out.println("Customers waiting at checkout: "
                + checkout.getQueueLength());

        System.out.println("Customers currently checking out: "
                + checkout.servingCashiers());

        if (totalDepartures > 0) {
            System.out.println("Average time in shop: "
                    + totalTimeInShop / totalDepartures);
        }

        System.out.println("===============================\n");

        controller.showEndTime(clock.getTime());
    }

    private void sendSimulationUpdate() {
        double averageTime = totalDepartures > 0
                ? totalTimeInShop / totalDepartures
                : 0;

        controller.updateSimulation(
                clock.getTime(),
                produceCustomers,
                bakeryCustomers,
                deliCustomers,
                checkout.getQueueLength(),
                checkout.servingCashiers(),
                totalArrivals,
                totalDepartures,
                totalArrivals - totalDepartures,
                averageTime
        );
    }
}
