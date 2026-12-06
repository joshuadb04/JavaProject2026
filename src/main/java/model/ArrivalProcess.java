package model;

import eduni.distributions.Negexp;

public class ArrivalProcess {

    private EventType eventType;
    private double averageInterval;
    private Negexp distribution;

    public ArrivalProcess(EventType eventType, double averageInterval) {
        this.eventType = eventType;
        setAverageInterval(averageInterval);
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public double getAverageInterval() {
        return averageInterval;
    }

    public void setAverageInterval(double averageInterval) {
        if (averageInterval <= 0) {
            throw new IllegalArgumentException("Average interval must be greater than zero.");
        }

        this.averageInterval = averageInterval;
        this.distribution = new Negexp(averageInterval);
    }

    public Event generateArrival(double currentTime, EventManager eventList) {
        double interval = distribution.sample();
        double arrivalTime = currentTime + interval;

        Event event = new Event(arrivalTime, eventType);
        eventList.addEvent(event);

        return event;
    }
}
