package com.order;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    public void testOrderFlow() {
        Order order = new Order();
        order.process();
        order.ship();
        order.deliver();

        assertEquals("DELIVERED", order.getStatus());
    }

    @Test
    public void testInvalidTransition() {
        Order order = new Order();
        assertThrows(IllegalStateException.class, () -> {
            order.ship();
        });
    }
}