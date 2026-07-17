package com.pragma.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {
    @Test
    public void testOrderCreation() {
        Order order = new Order();
        assertNotNull(order);
    }

    @Test
    public void testOrderGettersAndSetters() {
        Order order = new Order();
        order.setId(1L);
        assertEquals(1L, order.getId());
    }

    @Test
    public void testOrderToString() {
        Order order = new Order();
        assertNotNull(order.toString());
    }
}