package model;

public class ArrivalProcess {
    private EventType eventType;
    private double averageInterval;

    public ArrivalProcess(EventType eventType, double averageInterval) {
        this.eventType = eventType;
        this.averageInterval = averageInterval;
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
        this.averageInterval = averageInterval;
    }


    public Event generateArrival(double currentTime, EventManager eventList) {

        double interval = Math.random() * averageInterval;

        double arrivalTime = currentTime + interval;

        Event event = new Event(arrivalTime, eventType);
        eventList.addEvent(event);
        return event;
    }
}
