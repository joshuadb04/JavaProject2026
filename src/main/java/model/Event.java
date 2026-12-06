package model;

public class Event {

    private Customer customer;
    private ServicePoint servicePoint;
    private double eventTime;
    private EventType eventType;

    public Event(double eventTime, EventType eventType) {
        this.eventTime = eventTime;
        this.eventType = eventType;
    }

    public Event(double eventTime, EventType eventType,
                 Customer customer, ServicePoint servicePoint) {
        this.eventTime = eventTime;
        this.eventType = eventType;
        this.customer = customer;
        this.servicePoint = servicePoint;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public ServicePoint getServicePoint() {
        return servicePoint;
    }

    public void setServicePoint(ServicePoint servicePoint) {
        this.servicePoint = servicePoint;
    }

    public EventType getEventType() {
        return eventType;
    }

    public double getEventTime() {
        return eventTime;
    }

    public void setEventTime(double eventTime) {
        this.eventTime = eventTime;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }
}