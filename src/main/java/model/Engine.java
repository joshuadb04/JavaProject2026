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
    private volatile boolean paused = false;
    private volatile boolean stopped = false;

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

    public void setSpeed(double speed) {
        if (speed <= 0) {
            throw new IllegalArgumentException("Speed must be positive.");
        }
        this.speed = speed;
    }

    public void pauseEngine() {
        paused = true;
    }

    public void resumeEngine() {
        paused = false;
    }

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

    public void stopEngine() {
        stopped = true;
        paused = false;
        interrupt();
    }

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

    protected abstract void initialization();

    protected abstract void runEvent(Event event);

    protected abstract void results();
}
