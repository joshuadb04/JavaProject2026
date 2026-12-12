package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CustomerTest {

    @Test
    public void timeInShopIsCalculatedCorrectly() {
        Customer customer = new Customer(5.0);
        customer.setDepartureTime(12.0);

        assertEquals(7.0, customer.getTimeInShop());
    }
}