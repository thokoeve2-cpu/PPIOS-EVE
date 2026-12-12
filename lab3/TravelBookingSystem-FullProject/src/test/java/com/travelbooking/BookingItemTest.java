package com.travelbooking;

import com.travelbooking.model.BookingItem;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BookingItemTest {

    @Test
    void calculatesSubtotal() {
        BookingItem item = new BookingItem(
                "Hotel accommodation",
                new BigDecimal("50.00"), 3);

        assertEquals(new BigDecimal("150.00"), item.subtotal());
    }

    @Test
    void identifiesComplimentaryItem() {
        BookingItem item = new BookingItem(
                "Free breakfast", BigDecimal.ZERO, 1);

        assertTrue(item.isComplimentary());
    }

    @Test
    void identifiesPaidItem() {
        BookingItem item = new BookingItem(
                "Flight ticket", new BigDecimal("120.00"), 1);

        assertFalse(item.isComplimentary());
    }

    @Test
    void acceptsZeroPrice() {
        BookingItem item = new BookingItem(
                "Free service", BigDecimal.ZERO, 2);

        assertEquals(BigDecimal.ZERO, item.subtotal());
    }

    @Test
    void rejectsNullDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookingItem(null, BigDecimal.TEN, 1));
    }

    @Test
    void rejectsBlankDescription() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookingItem(" ", BigDecimal.TEN, 1));
    }

    @Test
    void rejectsNullPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookingItem("Ticket", null, 1));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookingItem("Ticket", new BigDecimal("-10"), 1));
    }

    @Test
    void rejectsZeroQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookingItem("Ticket", BigDecimal.TEN, 0));
    }

    @Test
    void rejectsNegativeQuantity() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookingItem("Ticket", BigDecimal.TEN, -1));
    }
}
