package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static model.EventType.ARRIVAL;

public class EventListTest {

    @Test
    public void eventsAreRetrievedInChronologicalOrder() {
        EventList eventList = new EventList();

        Event eventA = new Event(10.0, ARRIVAL);
        Event eventB = new Event(3.0, ARRIVAL);
        Event eventC = new Event(7.0, ARRIVAL);

        eventList.addEvent(eventA);
        eventList.addEvent(eventB);
        eventList.addEvent(eventC);

        Event firstEvent = eventList.getNextEvent();
        Event secondEvent = eventList.getNextEvent();
        Event thirdEvent = eventList.getNextEvent();

        assertEquals(3.0, firstEvent.getEventTime());
        assertEquals(7.0, secondEvent.getEventTime());
        assertEquals(10.0, thirdEvent.getEventTime());
    }
}