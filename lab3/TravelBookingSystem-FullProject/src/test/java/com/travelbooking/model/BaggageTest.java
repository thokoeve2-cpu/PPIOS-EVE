package com.travelbooking.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaggageTest {

    @Test
    void shouldCreateBaggage() {
        Baggage baggage = new Baggage("BAG-001", 20, 25);

        assertEquals("BAG-001", baggage.getTag());
        assertEquals(20.0, baggage.getWeightKg());
        assertEquals(25, baggage.getMaxWeightKg());
        assertFalse(baggage.isCheckedIn());
        assertFalse(baggage.isOverLimit());
    }

    @Test
    void shouldUpdateWeight() {
        Baggage baggage = new Baggage("BAG-001", 20, 25);

        baggage.setWeight(23);

        assertEquals(23.0, baggage.getWeightKg());
    }

    @Test
    void shouldRejectInvalidWeight() {
        Baggage baggage = new Baggage("BAG-001", 20, 25);

        assertThrows(IllegalArgumentException.class,
                () -> baggage.setWeight(0));

        assertThrows(IllegalArgumentException.class,
                () -> baggage.setWeight(-5));

        assertThrows(IllegalArgumentException.class,
                () -> baggage.setWeight(26));
    }

    @Test
    void shouldCheckInBaggage() {
        Baggage baggage = new Baggage("BAG-001", 20, 25);

        baggage.checkIn();

        assertTrue(baggage.isCheckedIn());
    }

    @Test
    void shouldRejectSecondCheckIn() {
        Baggage baggage = new Baggage("BAG-001", 20, 25);
        baggage.checkIn();

        assertThrows(IllegalStateException.class,
                baggage::checkIn);
    }

    @Test
    void shouldRejectInvalidConstructorValues() {
        assertThrows(IllegalArgumentException.class,
                () -> new Baggage(null, 20, 25));

        assertThrows(IllegalArgumentException.class,
                () -> new Baggage(" ", 20, 25));

        assertThrows(IllegalArgumentException.class,
                () -> new Baggage("BAG-001", 0, 25));

        assertThrows(IllegalArgumentException.class,
                () -> new Baggage("BAG-001", 20, 0));
    }

    @Test
    void shouldAllowWeightEqualToMaximum() {
        Baggage baggage = new Baggage("BAG-001", 25, 25);

        assertFalse(baggage.isOverLimit());
        assertEquals(25.0, baggage.getWeightKg());
    }
}
