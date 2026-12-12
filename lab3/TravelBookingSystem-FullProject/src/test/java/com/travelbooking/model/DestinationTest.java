package com.travelbooking.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DestinationTest {

    private Destination createDestination() {
        Country country = new Country("BY", "Belarus", "+375");
        City city = new City("Minsk", country, "Europe/Minsk");
        return new Destination("DEST-001", "Minsk", "Capital of Belarus", city);
    }

    @Test
    void shouldReturnDestinationDetails() {
        Destination destination = createDestination();

        assertEquals("DEST-001", destination.getDestinationId());
        assertEquals("Minsk", destination.getName());
        assertEquals("Capital of Belarus", destination.getDescription());
        assertEquals("Minsk", destination.getCity().getName());
        assertFalse(destination.isFeatured());
    }

    @Test
    void shouldUpdateDestinationDetails() {
        Destination destination = createDestination();

        destination.updateDetails("  Warsaw  ", "  Capital of Poland  ");

        assertEquals("Warsaw", destination.getName());
        assertEquals("Capital of Poland", destination.getDescription());
    }

    @Test
    void shouldRejectInvalidDestinationDetails() {
        Destination destination = createDestination();

        assertThrows(IllegalArgumentException.class,
                () -> destination.updateDetails(null, "Description"));
        assertThrows(IllegalArgumentException.class,
                () -> destination.updateDetails("Minsk", null));
        assertThrows(IllegalArgumentException.class,
                () -> destination.updateDetails(" ", "Description"));
        assertThrows(IllegalArgumentException.class,
                () -> destination.updateDetails("Minsk", " "));
    }

    @Test
    void shouldFeatureDestination() {
        Destination destination = createDestination();

        destination.feature();

        assertTrue(destination.isFeatured());
    }

    @Test
    void shouldRemoveDestinationFeature() {
        Destination destination = createDestination();

        destination.feature();
        destination.removeFeature();

        assertFalse(destination.isFeatured());
    }

    @Test
    void shouldDisplayDestinationLocation() {
        Destination destination = createDestination();

        assertEquals("Minsk - Minsk, Belarus", destination.displayLocation());
    }

    @Test
    void shouldRejectBlankDestinationId() {
        Country country = new Country("BY", "Belarus", "+375");
        City city = new City("Minsk", country, "Europe/Minsk");

        assertThrows(IllegalArgumentException.class,
                () -> new Destination(" ", "Minsk", "Capital", city));
    }

    @Test
    void shouldRejectNullCity() {
        assertThrows(NullPointerException.class,
                () -> new Destination("DEST-002", "Minsk", "Capital", null));
    }
}
