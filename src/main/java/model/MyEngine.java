package model;

import controller.IControllerMtoV;
import eduni.distributions.Normal;

/**
 * Implements the supermarket simulation.
 * Handles customer arrivals, shopping activities, checkout services,
 * departures, and the collection of simulation statistics.
 */
public class MyEngine extends Engine {

    /** The average number of customer arrivals per time unit. */
    private double arrivalRate;

    /** The number of checkout cashiers. */
    private int checkoutCashiers;

    /** Generates customer arrival events. */
    private ArrivalProcess arrivalProcess;

    /** Probability distribution for produce shopping duration. */
    private Normal produceTime;

    /** Probability distribution for bakery shopping duration. */
    private Normal bakeryTime;

    /** Probability distribution for deli shopping duration. */
    private Normal deliTime;

    /** Probability distribution for checkout duration. */
    private Normal checkoutTime;

    /** The checkout service point. */
    private ServicePoint checkout;

    /** Total number of customers who have arrived. */
    private int totalArrivals = 0;

    /** Total number of customers who have departed. */
    private int totalDepartures = 0;

    /** Sum of the time spent in the supermarket by departed customers. */
    private double totalTimeInShop = 0;

    /** Number of customers currently shopping in the produce department. */
    private int produceCustomers = 0;

    /** Number of customers currently shopping in the bakery department. */
    private int bakeryCustomers = 0;

    /** Number of customers currently shopping in the deli department. */
    private int deliCustomers = 0;

    /**
     * Creates the supermarket simulation with the specified settings.
     *
     * @param controller the controller used to communicate with the view
     * @param simulationTime the maximum simulation duration
     * @param arrivalRate the average customer arrival rate
     * @param checkoutCashiers the number of checkout cashiers
     * @throws IllegalArgumentException if the arrival rate or cashier count
     *                                  is zero or negative
     */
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

    /**
     * Initializes the simulation clock, checkout service point,
     * arrival process, and shopping and checkout time distributions.
     * Also schedules the first customer arrival.
     */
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

    /**
     * Processes an event according to its event type.
     *
     * @param event the event to process
     */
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
    }

    /**
     * Handles a customer arrival.
     * Creates a customer, randomly selects a shopping department,
     * schedules the end of shopping, and generates the next arrival.
     */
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

    /**
     * Handles the end of a customer's shopping or checkout service.
     * Customers finishing shopping are added to the checkout queue.
     * Customers finishing checkout are scheduled for departure.
     *
     * @param event the event representing the end of service
     */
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

    /**
     * Starts checkout service for a customer.
     * Records the service start time, schedules the end of checkout,
     * and updates the customer animation.
     *
     * @param customer the customer starting checkout
     * @param point the checkout service point
     */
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

    /**
     * Generates a positive duration using the specified normal distribution.
     * Repeats sampling until a positive value is obtained.
     *
     * @param distribution the normal distribution used for sampling
     * @return a positive sampled duration
     */
    private double generatePositiveTime(Normal distribution) {

        double duration;

        do {
            duration = distribution.sample();
        } while (duration <= 0);

        return duration;
    }

    /**
     * Handles a customer leaving the supermarket.
     * Records the departure time and updates the total departure count
     * and time spent in the supermarket.
     *
     * @param event the departure event
     */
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

    /**
     * Displays the final simulation results, including customer counts,
     * checkout queue status, and average time spent in the supermarket.
     */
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

    /**
     * Calculates the current average time in the supermarket
     * and sends updated simulation statistics to the controller.
     */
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