package model;

/**
 * Defines the operations for managing simulation events.
 */
public interface EventManager {

    /**
     * Adds an event to the event manager.
     *
     * @param event the event to add
     */
    void addEvent(Event event);

    /**
     * Retrieves and removes the next event.
     *
     * @return the next event
     */
    Event getNextEvent();

    /**
     * Checks whether the event manager contains any events.
     *
     * @return true if events are available, otherwise false
     */
    boolean hasEvents();
}