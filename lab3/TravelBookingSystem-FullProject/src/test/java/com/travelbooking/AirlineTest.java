package com.travelbooking;

import com.travelbooking.model.Airline;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AirlineTest {

    private Airline createAirline() {
        return new Airline("BA", "British Airways", "support@ba.com");
    }

    @Test
    void createsAirlineSuccessfully() {
        Airline airline = createAirline();

        assertEquals("BA", airline.getCode());
        assertEquals("British Airways", airline.getName());
    }

    @Test
    void acceptsTwoAndThreeCharacterCodes() {
        assertDoesNotThrow(() ->
                new Airline("BA", "British Airways", "support@ba.com"));

        assertDoesNotThrow(() ->
                new Airline("ABC", "Airline Company", "help@abc.com"));
    }

    @Test
    void rejectsInvalidAirlineCodes() {
        assertThrows(IllegalArgumentException.class,
                () -> new Airline(null, "Airline", "help@test.com"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("A", "Airline", "help@test.com"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("ABCD", "Airline", "help@test.com"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("ab", "Airline", "help@test.com"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("A B", "Airline", "help@test.com"));
    }

    @Test
    void rejectsInvalidNamesDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Airline("BA", null, "help@test.com"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("BA", " ", "help@test.com"));
    }

    @Test
    void trimsNameDuringCreation() {
        Airline airline = new Airline(
                "BA", "  British Airways  ", "support@ba.com");

        assertEquals("British Airways", airline.getName());
    }

    @Test
    void renamesAirlineAndTrimsName() {
        Airline airline = createAirline();

        airline.rename("  Zimbabwe Airways  ");

        assertEquals("Zimbabwe Airways", airline.getName());
    }

    @Test
    void rejectsInvalidRename() {
        Airline airline = createAirline();

        assertThrows(IllegalArgumentException.class,
                () -> airline.rename(null));

        assertThrows(IllegalArgumentException.class,
                () -> airline.rename(" "));
    }

    @Test
    void acceptsValidSupportEmails() {
        assertDoesNotThrow(() ->
                new Airline("BA", "Airline", "support@example.com"));

        assertDoesNotThrow(() ->
                new Airline("BA", "Airline", "first.last@company.co.uk"));

        assertDoesNotThrow(() ->
                new Airline("BA", "Airline", "help+travel@example.org"));
    }

    @Test
    void rejectsInvalidSupportEmailsDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Airline("BA", "Airline", null));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("BA", "Airline", "invalid-email"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("BA", "Airline", "missing-domain@"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("BA", "Airline", "@example.com"));

        assertThrows(IllegalArgumentException.class,
                () -> new Airline("BA", "Airline", "two words@example.com"));
    }

    @Test
    void updatesSupportEmailSuccessfully() {
        Airline airline = createAirline();

        assertDoesNotThrow(() ->
                airline.setSupportEmail("contact@airline.org"));
    }

    @Test
    void rejectsInvalidSupportEmailUpdates() {
        Airline airline = createAirline();

        assertThrows(IllegalArgumentException.class,
                () -> airline.setSupportEmail(null));

        assertThrows(IllegalArgumentException.class,
                () -> airline.setSupportEmail("not-an-email"));

        assertThrows(IllegalArgumentException.class,
                () -> airline.setSupportEmail("missing@domain"));

        assertThrows(IllegalArgumentException.class,
                () -> airline.setSupportEmail("name @example.com"));
    }

    @Test
    void matchesAirlineCodeIgnoringCase() {
        Airline airline = createAirline();

        assertTrue(airline.hasCode("BA"));
        assertTrue(airline.hasCode("ba"));
        assertTrue(airline.hasCode(" Ba "));
    }

    @Test
    void doesNotMatchDifferentOrNullCode() {
        Airline airline = createAirline();

        assertFalse(airline.hasCode("AA"));
        assertFalse(airline.hasCode(null));
        assertFalse(airline.hasCode(""));
    }
}
