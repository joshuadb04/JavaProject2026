package model;

/**
 * Represents an event in the supermarket simulation.
 * Stores the event time, event type, and associated customer
 * and service point when applicable.
 */
public class Event {

    /** The customer associated with the event. */
    private Customer customer;

    /** The service point associated with the event. */
    private ServicePoint servicePoint;

    /** The simulation time when the event occurs. */
    private double eventTime;

    /** The type of event. */
    private EventType eventType;

    /**
     * Creates an event with a specified time and type.
     *
     * @param eventTime the time when the event occurs
     * @param eventType the type of event
     */
    public Event(double eventTime, EventType eventType) {
        this.eventTime = eventTime;
        this.eventType = eventType;
    }

    /**
     * Creates an event with a specified time, type, customer, and service point.
     *
     * @param eventTime the time when the event occurs
     * @param eventType the type of event
     * @param customer the customer associated with the event
     * @param servicePoint the service point associated with the event
     */
    public Event(double eventTime, EventType eventType,
                 Customer customer, ServicePoint servicePoint) {
        this.eventTime = eventTime;
        this.eventType = eventType;
        this.customer = customer;
        this.servicePoint = servicePoint;
    }

    /**
     * Returns the customer associated with the event.
     *
     * @return the associated customer
     */
    public Customer getCustomer() {
        return customer;
    }

    /**
     * Sets the customer associated with the event.
     *
     * @param customer the associated customer
     */
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    /**
     * Returns the service point associated with the event.
     *
     * @return the associated service point
     */
    public ServicePoint getServicePoint() {
        return servicePoint;
    }

    /**
     * Sets the service point associated with the event.
     *
     * @param servicePoint the associated service point
     */
    public void setServicePoint(ServicePoint servicePoint) {
        this.servicePoint = servicePoint;
    }

    /**
     * Returns the type of event.
     *
     * @return the event type
     */
    public EventType getEventType() {
        return eventType;
    }

    /**
     * Returns the time when the event occurs.
     *
     * @return the event time
     */
    public double getEventTime() {
        return eventTime;
    }

    /**
     * Sets the time when the event occurs.
     *
     * @param eventTime the new event time
     */
    public void setEventTime(double eventTime) {
        this.eventTime = eventTime;
    }

    /**
     * Sets the type of event.
     *
     * @param eventType the new event type
     */
    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }
}