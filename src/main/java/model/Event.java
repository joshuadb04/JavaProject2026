package model;

public class Event {
    private double eventTime;
    private EventType eventType;

    public Event(double eventTime, EventType eventType){
        this.eventTime = eventTime;
        this.eventType = eventType;
    }

    public EventType getEventType(){
        return eventType;
    }

    public double getEventTime(){
        return eventTime;
    }

    public void setEventTime(double eventTime){
        this.eventTime = eventTime;
    }
    public void setEventType(EventType eventType){
        this.eventType = eventType;
    }


}
