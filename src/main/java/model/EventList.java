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
        events.add(position,event);
    }

    @Override
    public Event getNextEvent(){
        return events.remove(0);
    }

    @Override
    public boolean hasEvents() {
        if (events.size() > 0) {
            return true;
        }
        return false;
    }
}
