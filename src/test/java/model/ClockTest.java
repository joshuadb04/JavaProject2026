package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertSame;
import model.Clock;

public class ClockTest {
    @Test
    public void clockIsSingleton(){
   Clock clock1 =  Clock.getInstance();
   Clock clock2 =  Clock.getInstance();
   assertSame(clock1, clock2);
    }



}
