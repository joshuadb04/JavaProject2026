package model;

import java.util.ArrayList;

/**
 * Stores simulation events in chronological order.
 * Implements EventManager to add, retrieve, and check events.
 */
public class EventList implements EventManager {

    /** The list of events, ordered by event time. */
    private ArrayList<Event> events = new ArrayList<Event>();

    /**
     * Adds an event at the correct position according to its event time.
     *
     * @param event the event to add
     */
    @Override
    public void addEvent(Event event) {
        int position = events.size();

        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getEventTime() > event.getEventTime()) {
                position = i;
                break;
            }
        }

        events.add(position, event);
    }

    /**
     * Retrieves and removes the earliest event.
     *
     * @return the earliest event, or null if the list is empty
     */
    @Override
    public Event getNextEvent() {
        if (events.isEmpty()) {
            return null;
        }

        return events.remove(0);
    }

    /**
     * Retrieves the earliest event without removing it.
     *
     * @return the earliest event, or null if the list is empty
     */
    public Event peekNextEvent() {
        if (events.isEmpty()) {
            return null;
        }

        return events.get(0);
    }

    /**
     * Checks whether the event list contains any events.
     *
     * @return true if the list contains events, otherwise false
     */
    @Override
    public boolean hasEvents() {
        return !events.isEmpty();
    }
}