package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ServicePointTest {

    @Test
    public void customerCanBeAddedToQueue() {
        ServicePoint checkout = new ServicePoint("Checkout", 2);
        Customer customer = new Customer(0.0);

        checkout.addToQueue(customer);

        assertEquals(1, checkout.getQueueLength());
        assertFalse(checkout.queueIsEmpty());
    }
}