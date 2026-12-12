package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class FlightSearchCriteriaTest {

    private Flight createFlight() {
        Country country = new Country("BY", "Belarus", "+375");
        City minsk = new City("Minsk", country, "Europe/Minsk");
        City warsaw = new City("Warsaw", country, "Europe/Warsaw");

        Airport from = new Airport("MSQ", "Minsk Airport", minsk);
        Airport to = new Airport("WAW", "Warsaw Airport", warsaw);

        Airline airline = new Airline("BT", "Belavia", "info@belavia.by");
        Aircraft aircraft = new Aircraft("EW-001", "Boeing 737");

        aircraft.addSeat(new Seat("1A", SeatClass.ECONOMY, true));
        aircraft.addSeat(new Seat("1B", SeatClass.ECONOMY, false));

        return new Flight(
                "BT101",
                airline,
                from,
                to,
                aircraft,
                LocalDateTime.of(2026, 12, 20, 10, 0),
                LocalDateTime.of(2026, 12, 20, 12, 0)
        );
    }

    @Test
    void shouldReturnSearchCriteriaDetails() {
        FlightSearchCriteria criteria = new FlightSearchCriteria(
                "MSQ", "WAW", LocalDate.of(2026, 12, 20), 2);

        assertEquals("MSQ", criteria.getFrom());
        assertEquals("WAW", criteria.getTo());
        assertEquals(LocalDate.of(2026, 12, 20), criteria.getDate());
        assertEquals(2, criteria.getPassengers());
    }

    @Test
    void shouldMatchAvailableFlight() {
        FlightSearchCriteria criteria = new FlightSearchCriteria(
                "MSQ", "WAW", LocalDate.of(2026, 12, 20), 2);

        assertTrue(criteria.matches(createFlight()));
    }

    @Test
    void shouldNotMatchNullFlight() {
        assertFalse(new FlightSearchCriteria(
                "MSQ", "WAW", LocalDate.of(2026, 12, 20), 1
        ).matches(null));
    }

    @Test
    void shouldNotMatchWrongRoute() {
        FlightSearchCriteria criteria = new FlightSearchCriteria(
                "MSQ", "LHR", LocalDate.of(2026, 12, 20), 1);

        assertFalse(criteria.matches(createFlight()));
    }

    @Test
    void shouldNotMatchWrongDate() {
        FlightSearchCriteria criteria = new FlightSearchCriteria(
                "MSQ", "WAW", LocalDate.of(2026, 12, 21), 1);

        assertFalse(criteria.matches(createFlight()));
    }

    @Test
    void shouldNotMatchCancelledFlight() {
        Flight flight = createFlight();
        flight.setStatus(FlightStatus.CANCELLED);

        FlightSearchCriteria criteria = new FlightSearchCriteria(
                "MSQ", "WAW", LocalDate.of(2026, 12, 20), 1);

        assertFalse(criteria.matches(flight));
    }

    @Test
    void shouldNotMatchArrivedFlight() {
        Flight flight = createFlight();
        flight.setStatus(FlightStatus.ARRIVED);

        FlightSearchCriteria criteria = new FlightSearchCriteria(
                "MSQ", "WAW", LocalDate.of(2026, 12, 20), 1);

        assertFalse(criteria.matches(flight));
    }

    @Test
    void shouldNotMatchInsufficientSeats() {

        Flight flight = createFlight();
        flight.getAircraft().getSeats().get(0).reserve();
        flight.getAircraft().getSeats().get(1).reserve();

        FlightSearchCriteria criteria = new FlightSearchCriteria(
                "MSQ", "WAW", LocalDate.of(2026, 12, 20), 1);

        assertFalse(criteria.matches(flight));
    }

    @Test
    void shouldRejectInvalidSearchCriteria() {
        LocalDate date = LocalDate.of(2026, 12, 20);

        assertThrows(IllegalArgumentException.class,
                () -> new FlightSearchCriteria(null, "WAW", date, 1));

        assertThrows(IllegalArgumentException.class,
                () -> new FlightSearchCriteria("MS", "WAW", date, 1));

        assertThrows(IllegalArgumentException.class,
                () -> new FlightSearchCriteria("MSQ", "MSQ", date, 1));

        assertThrows(IllegalArgumentException.class,
                () -> new FlightSearchCriteria("MSQ", "WAW", null, 1));

        assertThrows(IllegalArgumentException.class,
                () -> new FlightSearchCriteria("MSQ", "WAW", date, 0));
    }
}
