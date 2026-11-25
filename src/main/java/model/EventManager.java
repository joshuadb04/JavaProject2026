package model;

public interface EventManager {

    public void addEvent(Event event);

    public Event getNextEvent();

    public boolean hasEvents();


}
