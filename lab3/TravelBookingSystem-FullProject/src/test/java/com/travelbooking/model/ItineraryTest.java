package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ItineraryTest {

    private Itinerary createItinerary() {
        return new Itinerary(
                "IT-001",
                LocalDate.of(2026, 12, 20),
                LocalDate.of(2026, 12, 25)
        );
    }

    @Test
    void shouldReturnItineraryDetails() {
        Itinerary itinerary = createItinerary();

        assertEquals("IT-001", itinerary.getId());
        assertEquals(LocalDate.of(2026, 12, 20), itinerary.getStartDate());
        assertEquals(LocalDate.of(2026, 12, 25), itinerary.getEndDate());
        assertEquals(6, itinerary.durationDays());
    }

    @Test
    void shouldAddActivities() {
        Itinerary itinerary = createItinerary();

        itinerary.addActivity("City tour");
        itinerary.addActivity("Museum visit");

        assertEquals(2, itinerary.getActivities().size());
        assertEquals(List.of("City tour", "Museum visit"),
                itinerary.getActivities());
    }

    @Test
    void shouldTrimActivityNames() {
        Itinerary itinerary = createItinerary();

        itinerary.addActivity("  City tour  ");

        assertEquals("City tour", itinerary.getActivities().get(0));
    }

    @Test
    void shouldRemoveExistingActivity() {
        Itinerary itinerary = createItinerary();
        itinerary.addActivity("City tour");

        assertTrue(itinerary.removeActivity("City tour"));
        assertTrue(itinerary.getActivities().isEmpty());
    }

    @Test
    void shouldReturnFalseWhenActivityDoesNotExist() {
        assertFalse(createItinerary().removeActivity("Museum visit"));
    }

    @Test
    void shouldRejectInvalidActivities() {
        Itinerary itinerary = createItinerary();

        assertThrows(IllegalArgumentException.class,
                () -> itinerary.addActivity(null));

        assertThrows(IllegalArgumentException.class,
                () -> itinerary.addActivity(" "));
    }

    @Test
    void shouldUpdateDates() {
        Itinerary itinerary = createItinerary();

        itinerary.setDates(
                LocalDate.of(2026, 12, 21),
                LocalDate.of(2026, 12, 23)
        );

        assertEquals(LocalDate.of(2026, 12, 21), itinerary.getStartDate());
        assertEquals(LocalDate.of(2026, 12, 23), itinerary.getEndDate());
        assertEquals(3, itinerary.durationDays());
    }

    @Test
    void shouldRejectInvalidDates() {
        Itinerary itinerary = createItinerary();

        assertThrows(IllegalArgumentException.class,
                () -> itinerary.setDates(null, LocalDate.now()));

        assertThrows(IllegalArgumentException.class,
                () -> itinerary.setDates(LocalDate.now(), null));

        assertThrows(IllegalArgumentException.class,
                () -> itinerary.setDates(
                        LocalDate.of(2026, 12, 25),
                        LocalDate.of(2026, 12, 20)));
    }

    @Test
    void shouldRejectBlankItineraryId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Itinerary(" ", LocalDate.now(), LocalDate.now()));
    }

    @Test
    void shouldReturnUnmodifiableActivities() {
        Itinerary itinerary = createItinerary();
        itinerary.addActivity("City tour");

        assertThrows(UnsupportedOperationException.class,
                () -> itinerary.getActivities().add("Shopping"));
    }
}
