package model;

/**
 * Defines the different types of events that can occur
 * during the supermarket simulation.
 */
public enum EventType {

    /** Represents a customer arriving at the supermarket. */
    ARRIVAL,

    /** Represents the start of a checkout service. */
    START_SERVICE,

    /** Represents the end of a shopping or checkout activity. */
    END_SERVICE,

    /** Represents a customer leaving the supermarket. */
    DEPARTURE;
}