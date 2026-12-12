package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class FlightTest {

    private Flight createFlight() {
        Country country = new Country("BY", "Belarus", "+375");
        City minsk = new City("Minsk", country, "Europe/Minsk");
        City warsaw = new City("Warsaw", country, "Europe/Warsaw");

        Airport from = new Airport("MSQ", "Minsk Airport", minsk);
        Airport to = new Airport("WAW", "Warsaw Airport", warsaw);

        Airline airline = new Airline("BT", "Belavia", "info@belavia.by");
        Aircraft aircraft = new Aircraft("EW-001", "Boeing 737");

        return new Flight(
                "BT101", airline, from, to, aircraft,
                LocalDateTime.of(2026, 12, 20, 10, 0),
                LocalDateTime.of(2026, 12, 20, 12, 0)
        );
    }

    @Test
    void shouldReturnFlightDetails() {
        Flight flight = createFlight();

        assertEquals("BT101", flight.getNumber());
        assertEquals(FlightStatus.SCHEDULED, flight.getStatus());
        assertEquals("BT", flight.getAirline().getCode());
        assertEquals("MSQ", flight.getFrom().getCode());
        assertEquals("WAW", flight.getTo().getCode());
        assertEquals(LocalDateTime.of(2026, 12, 20, 12, 0),
                flight.getArrival());
        assertNotNull(flight.getAircraft());
        assertNotNull(flight.getDeparture());
    }

    @Test
    void shouldRescheduleFlight() {
        Flight flight = createFlight();

        LocalDateTime departure = LocalDateTime.of(2026, 12, 21, 9, 0);
        LocalDateTime arrival = LocalDateTime.of(2026, 12, 21, 11, 0);

        flight.reschedule(departure, arrival);

        assertEquals(departure, flight.getDeparture());
        assertEquals(arrival, flight.getArrival());
    }

    @Test
    void shouldRejectInvalidRescheduling() {
        Flight flight = createFlight();

        assertThrows(IllegalArgumentException.class,
                () -> flight.reschedule(null, LocalDateTime.now()));

        assertThrows(IllegalArgumentException.class,
                () -> flight.reschedule(LocalDateTime.now(), null));

        assertThrows(IllegalArgumentException.class,
                () -> flight.reschedule(
                        LocalDateTime.of(2026, 12, 20, 12, 0),
                        LocalDateTime.of(2026, 12, 20, 10, 0)));
    }

    @Test
    void shouldNotReopenCancelledFlight() {
        Flight flight = createFlight();
        flight.setStatus(FlightStatus.CANCELLED);

        assertThrows(IllegalStateException.class,
                () -> flight.setStatus(FlightStatus.SCHEDULED));
    }

    @Test
    void shouldRejectInvalidFlightDetails() {
        Flight flight = createFlight();

        assertThrows(IllegalArgumentException.class, () ->
                new Flight("", flight.getAirline(),
                        flight.getFrom(), flight.getTo(),
                        flight.getAircraft(),
                        flight.getDeparture(), flight.getArrival()));

        assertThrows(IllegalArgumentException.class, () ->
                new Flight("BT102", flight.getAirline(),
                        flight.getFrom(), flight.getFrom(),
                        flight.getAircraft(),
                        flight.getDeparture(), flight.getArrival()));
    }
}
