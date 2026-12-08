package model;

import controller.IControllerMtoV;

public abstract class Engine extends Thread {

    private double simulationTime = 0;
    private long delay = 0;

    protected Clock clock;
    protected EventList eventList;
    protected ServicePoint[] servicePoints;
    protected IControllerMtoV controller;
    private volatile double speed = 1.0;

    public Engine(IControllerMtoV controller) {
        this.controller = controller;
        clock = Clock.getInstance();
        eventList = new EventList();
    }

    public void setSimulationTime(double time) {
        simulationTime = time;
    }

    public void setDelay(long time) {
        delay = time;
    }

    public long getDelay() {
        return delay;
    }

    @Override
    public void run() {
        initialization();

        while (simulate()) {

            Event nextEvent = eventList.peekNextEvent();

            if (nextEvent == null) {
                break;
            }

            double timeDifference =
                    nextEvent.getEventTime() - clock.getTime();

            delay(timeDifference);

            clock.setTime(nextEvent.getEventTime());

            runBEvents();
            tryCEvents();
        }

        results();
    }

    private void runBEvents() {
        while (eventList.hasEvents()
                && eventList.peekNextEvent().getEventTime() == clock.getTime()) {

            runEvent(eventList.getNextEvent());
        }
    }

    protected void tryCEvents() {
        for (ServicePoint point : servicePoints) {
            while (point.hasFreeCashiers() && !point.queueIsEmpty()) {
                Customer customer = point.startService();
                beginService(customer, point);
            }
        }
    }

    protected abstract void beginService(Customer customer, ServicePoint point);

    private boolean simulate() {
        Event nextEvent = eventList.peekNextEvent();

        return clock.getTime() < simulationTime
                && nextEvent != null
                && nextEvent.getEventTime() <= simulationTime;
    }

    private void delay(double simulationInterval) {
        long realMilliseconds =
                (long) (simulationInterval * 1000 / speed);

        try {
            Thread.sleep(realMilliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void setSpeed(double speed) {
        if (speed <= 0) {
            throw new IllegalArgumentException("Speed must be positive.");
        }
        this.speed = speed;
    }

    protected abstract void initialization();

    protected abstract void runEvent(Event event);

    protected abstract void results();
}
