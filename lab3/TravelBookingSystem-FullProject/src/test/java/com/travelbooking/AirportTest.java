package com.travelbooking;

import com.travelbooking.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AirportTest {

    private City createCity() {
        Country country = new Country("BY", "Belarus", "+375");
        return new City("Minsk", country, "Europe/Minsk");
    }

    private Airport createAirport() {
        return new Airport("MSQ", "Minsk National Airport", createCity());
    }

    @Test
    void createsAirportSuccessfully() {
        Airport airport = createAirport();

        assertEquals("MSQ", airport.getCode());
        assertEquals("Minsk National Airport", airport.getName());
        assertNotNull(airport.getCity());
    }

    @Test
    void acceptsValidThreeLetterAirportCodes() {
        assertDoesNotThrow(() -> new Airport("JFK", "Airport", createCity()));
        assertDoesNotThrow(() -> new Airport("MSQ", "Airport", createCity()));
    }

    @Test
    void rejectsInvalidAirportCodes() {
        assertThrows(IllegalArgumentException.class,
                () -> new Airport(null, "Airport", createCity()));
        assertThrows(IllegalArgumentException.class,
                () -> new Airport("MS", "Airport", createCity()));
        assertThrows(IllegalArgumentException.class,
                () -> new Airport("MSQQ", "Airport", createCity()));
        assertThrows(IllegalArgumentException.class,
                () -> new Airport("msq", "Airport", createCity()));
        assertThrows(IllegalArgumentException.class,
                () -> new Airport("M1Q", "Airport", createCity()));
    }

    @Test
    void rejectsInvalidNameDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Airport("MSQ", null, createCity()));
        assertThrows(IllegalArgumentException.class,
                () -> new Airport("MSQ", " ", createCity()));
    }

    @Test
    void trimsNameDuringCreation() {
        Airport airport = new Airport(
                "MSQ", "  Minsk Airport  ", createCity());

        assertEquals("Minsk Airport", airport.getName());
    }

    @Test
    void rejectsNullCity() {
        assertThrows(NullPointerException.class,
                () -> new Airport("MSQ", "Minsk Airport", null));
    }

    @Test
    void renamesAirportAndTrimsName() {
        Airport airport = createAirport();

        airport.rename("  Minsk International Airport  ");

        assertEquals("Minsk International Airport", airport.getName());
    }

    @Test
    void rejectsInvalidRename() {
        Airport airport = createAirport();

        assertThrows(IllegalArgumentException.class,
                () -> airport.rename(null));
        assertThrows(IllegalArgumentException.class,
                () -> airport.rename(" "));
    }

    @Test
    void servesMatchingCity() {
        Airport airport = createAirport();

        assertTrue(airport.serves("Minsk"));
    }

    @Test
    void servesCityIgnoringCase() {
        Airport airport = createAirport();

        assertTrue(airport.serves("MINSK"));
        assertTrue(airport.serves("minsk"));
    }

    @Test
    void servesCityIgnoringSurroundingSpaces() {
        Airport airport = createAirport();

        assertTrue(airport.serves("  Minsk  "));
    }

    @Test
    void doesNotServeDifferentCity() {
        Airport airport = createAirport();

        assertFalse(airport.serves("Warsaw"));
    }

    @Test
    void doesNotServeNullOrBlankCityName() {
        Airport airport = createAirport();

        assertFalse(airport.serves(null));
        assertFalse(airport.serves(""));
        assertFalse(airport.serves(" "));
    }
}
