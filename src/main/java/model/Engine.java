package model;

import controller.IControllerMtoV;

/**
 * Provides the base functionality for running the supermarket simulation.
 * Runs the simulation on a separate thread and manages its timing,
 * events, pausing, resuming, and stopping.
 * Concrete simulation engines implement the abstract methods.
 */
public abstract class Engine extends Thread {

    /** The maximum simulation time. */
    private double simulationTime = 0;

    /** The delay used by the simulation. */
    private long delay = 0;

    /** The simulation clock. */
    protected Clock clock;

    /** The list of scheduled simulation events. */
    protected EventList eventList;

    /** The service points used in the simulation. */
    protected ServicePoint[] servicePoints;

    /** The controller used to update the simulation view. */
    protected IControllerMtoV controller;

    /** The simulation speed multiplier. */
    private volatile double speed = 1.0;

    /** Indicates whether the simulation is paused. */
    private volatile boolean paused = false;

    /** Indicates whether the simulation has been stopped. */
    private volatile boolean stopped = false;

    /**
     * Creates an engine and initializes its controller, clock, and event list.
     *
     * @param controller the controller used to communicate with the view
     */
    public Engine(IControllerMtoV controller) {
        this.controller = controller;
        clock = Clock.getInstance();
        eventList = new EventList();
    }

    /**
     * Sets the maximum simulation time.
     *
     * @param time the simulation duration
     */
    public void setSimulationTime(double time) {
        simulationTime = time;
    }

    /**
     * Sets the delay used by the simulation.
     *
     * @param time the delay in milliseconds
     */
    public void setDelay(long time) {
        delay = time;
    }

    /**
     * Returns the current simulation delay.
     *
     * @return the delay in milliseconds
     */
    public long getDelay() {
        return delay;
    }

    /**
     * Sets the simulation speed.
     *
     * @param speed the speed multiplier
     * @throws IllegalArgumentException if the speed is zero or negative
     */
    public void setSpeed(double speed) {
        if (speed <= 0) {
            throw new IllegalArgumentException("Speed must be positive.");
        }
        this.speed = speed;
    }

    /**
     * Pauses the simulation.
     */
    public void pauseEngine() {
        paused = true;
    }

    /**
     * Resumes the simulation.
     */
    public void resumeEngine() {
        paused = false;
    }

    /**
     * Waits while the simulation is paused.
     * Checks periodically whether the simulation can continue.
     */
    private void waitIfPaused() {
        while (paused) {
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    /**
     * Stops the simulation and interrupts the simulation thread.
     */
    public void stopEngine() {
        stopped = true;
        paused = false;
        interrupt();
    }

    /**
     * Runs the simulation thread.
     * Initializes the simulation, processes scheduled events,
     * and displays the results when the simulation finishes.
     */
    @Override
    public void run() {
        initialization();

        while (simulate() && !stopped) {

            waitIfPaused();

            Event nextEvent = eventList.peekNextEvent();

            if (nextEvent == null) {
                break;
            }

            double timeDifference =
                    nextEvent.getEventTime() - clock.getTime();

            delay(timeDifference);

            if (stopped) {
                break;
            }

            waitIfPaused();

            clock.setTime(nextEvent.getEventTime());
            controller.updateSimulationTime(clock.getTime());

            runBEvents();
            tryCEvents();
        }

        if (!stopped) {
            results();
        }
    }

    /**
     * Processes all events scheduled at the current simulation time.
     */
    private void runBEvents() {
        while (eventList.hasEvents()
                && eventList.peekNextEvent().getEventTime() == clock.getTime()) {

            runEvent(eventList.getNextEvent());
        }
    }

    /**
     * Checks service points and starts service for waiting customers
     * whenever a cashier is available.
     */
    protected void tryCEvents() {
        for (ServicePoint point : servicePoints) {
            while (point.hasFreeCashiers() && !point.queueIsEmpty()) {
                Customer customer = point.startService();
                beginService(customer, point);
            }
        }
    }

    /**
     * Defines how service begins for a customer at a service point.
     *
     * @param customer the customer starting service
     * @param point the service point providing the service
     */
    protected abstract void beginService(Customer customer, ServicePoint point);

    /**
     * Checks whether the simulation should continue.
     *
     * @return true if the simulation time and next event allow it to continue
     */
    private boolean simulate() {
        Event nextEvent = eventList.peekNextEvent();

        return clock.getTime() < simulationTime
                && nextEvent != null
                && nextEvent.getEventTime() <= simulationTime;
    }

    /**
     * Delays the simulation according to the simulation interval and speed.
     * Checks periodically whether the simulation has been paused or interrupted.
     *
     * @param simulationInterval the time interval to wait
     */
    private void delay(double simulationInterval) {
        double remainingTime = simulationInterval;

        while (remainingTime > 0) {
            waitIfPaused();

            long sleepTime = (long) Math.min(remainingTime * 1000 / speed, 50);
            long actualSleepTime = Math.max(sleepTime, 1);

            try {
                Thread.sleep(actualSleepTime);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            remainingTime -= actualSleepTime * speed / 1000.0;
        }
    }

    /**
     * Initializes the simulation before event processing begins.
     */
    protected abstract void initialization();

    /**
     * Processes a scheduled simulation event.
     *
     * @param event the event to process
     */
    protected abstract void runEvent(Event event);

    /**
     * Calculates and displays the simulation results after completion.
     */
    protected abstract void results();
}