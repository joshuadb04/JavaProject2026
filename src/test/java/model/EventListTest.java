package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static model.EventType.ARRIVAL;

public class EventListTest {
    EventList eventList = new EventList();
    Event eventa = new Event(10.0, ARRIVAL);
    Event eventb = new Event(3.0, ARRIVAL);
    Event eventc = new Event(7.0, ARRIVAL);

@Test
public void eventsAreRetrievedInChronologicalOrder(){
    eventList.addEvent(eventa);
    eventList.addEvent(eventb);
    eventList.addEvent(eventc);
    Event firstEvent =  eventList.getNextEvent();
    Event secondEvent =  eventList.getNextEvent();
    Event thirdEvent =  eventList.getNextEvent();

    assertEquals(3.0, firstEvent.getEventTime());
    assertEquals(7.0, secondEvent.getEventTime());
    assertEquals(10.0, thirdEvent.getEventTime());


}

}
