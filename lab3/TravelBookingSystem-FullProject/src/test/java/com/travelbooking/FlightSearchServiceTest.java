package com.travelbooking;

import com.travelbooking.model.*;
import com.travelbooking.service.FlightSearchService;
import com.travelbooking.exception.FlightNotAvailableException;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class FlightSearchServiceTest {

    private Flight createFlight(String number, String from, String to,
                                 LocalDate date, int seats) {
        Country country = new Country("BY", "Belarus", "+375");
        City city1 = new City("Minsk", country, "Europe/Minsk");
        City city2 = new City("Warsaw", country, "Europe/Warsaw");

        Airport departure = new Airport(from, "Departure Airport", city1);
        Airport arrival = new Airport(to, "Arrival Airport", city2);

        Airline airline = new Airline("BY", "Belavia", "info@belavia.by");
        Aircraft aircraft = new Aircraft("EW-001", "Boeing 737");

        for (int i = 1; i <= seats; i++) {
            aircraft.addSeat(new Seat(i + "A", SeatClass.ECONOMY, true));
        }

        LocalDateTime departureTime = date.atTime(10, 0);
        LocalDateTime arrivalTime = date.atTime(12, 0);

        return new Flight(number, airline, departure, arrival,
                aircraft, departureTime, arrivalTime);
    }

    @Test
    void addsAndSearchesMatchingFlight() {
        FlightSearchService service = new FlightSearchService();
        LocalDate date = LocalDate.of(2030, 5, 10);

        Flight flight = createFlight("B271", "MSQ", "WAW", date, 5);
        service.addFlight(flight);

        FlightSearchCriteria criteria =
                new FlightSearchCriteria("MSQ", "WAW", date, 2);

        assertEquals(1, service.search(criteria).size());
        assertEquals("B271", service.search(criteria).get(0).getNumber());
    }

    @Test
    void returnsEmptyForNonMatchingRoute() {
        FlightSearchService service = new FlightSearchService();
        LocalDate date = LocalDate.of(2030, 5, 10);

        service.addFlight(createFlight("B271", "MSQ", "WAW", date, 5));

        FlightSearchCriteria criteria =
                new FlightSearchCriteria("MSQ", "VNO", date, 1);

        assertTrue(service.search(criteria).isEmpty());
    }

    @Test
    void returnsEmptyWhenThereAreNotEnoughSeats() {
        FlightSearchService service = new FlightSearchService();
        LocalDate date = LocalDate.of(2030, 5, 10);

        service.addFlight(createFlight("B271", "MSQ", "WAW", date, 1));

        FlightSearchCriteria criteria =
                new FlightSearchCriteria("MSQ", "WAW", date, 3);

        assertTrue(service.search(criteria).isEmpty());
    }

    @Test
    void rejectsNullSearchCriteria() {
        FlightSearchService service = new FlightSearchService();

        assertThrows(IllegalArgumentException.class,
                () -> service.search(null));
    }

    @Test
    void findsBookableFlightIgnoringCase() {
        FlightSearchService service = new FlightSearchService();
        LocalDate date = LocalDate.of(2030, 5, 10);

        service.addFlight(createFlight("B271", "MSQ", "WAW", date, 5));

        assertEquals("B271", service.requireBookable("b271").getNumber());
    }

    @Test
    void rejectsUnknownFlightNumber() {
        FlightSearchService service = new FlightSearchService();

        assertThrows(FlightNotAvailableException.class,
                () -> service.requireBookable("UNKNOWN"));
    }

    @Test
    void rejectsCancelledFlight() {
        FlightSearchService service = new FlightSearchService();
        LocalDate date = LocalDate.of(2030, 5, 10);

        Flight flight = createFlight("B271", "MSQ", "WAW", date, 5);
        flight.setStatus(FlightStatus.CANCELLED);
        service.addFlight(flight);

        assertThrows(FlightNotAvailableException.class,
                () -> service.requireBookable("B271"));
    }

    @Test
    void rejectsNullFlight() {
        FlightSearchService service = new FlightSearchService();

        assertThrows(NullPointerException.class,
                () -> service.addFlight(null));
    }
}
