package model;

import java.util.ArrayList;

public class EventList implements EventManager {

    private ArrayList<Event> events = new ArrayList<Event>();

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

    @Override
    public Event getNextEvent() {
        if (events.isEmpty()) {
            return null;
        }

        return events.remove(0);
    }

    public Event peekNextEvent() {
        if (events.isEmpty()) {
            return null;
        }

        return events.get(0);
    }

    @Override
    public boolean hasEvents() {
        return !events.isEmpty();
    }
}