package com.travelbooking;

import com.travelbooking.model.*;
import com.travelbooking.service.*;
import com.travelbooking.exception.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;

class AdditionalDomainTest {
    private Passenger passenger(String id, String first, String last) {
        return new Passenger(id, first, last, LocalDate.of(1998, 4, 12),
                new ContactInfo(first.toLowerCase() + "@example.com", "+263771234567"));
    }
    private City minsk() { return new City("Minsk", new Country("BY", "Belarus", "+375"), "Europe/Minsk"); }

    @Test void addressAndContactRejectInvalidValues() {
        Address a = new Address("1 Main", "Minsk", "Belarus", "220000");
        assertTrue(a.isInCity("minsk"));
        assertFalse(a.isInCity("Warsaw"));
        assertThrows(IllegalArgumentException.class, () -> new Address("", "Minsk", "Belarus", "1"));
        ContactInfo c = new ContactInfo("a@b.com", "+123456789");
        assertTrue(c.hasEmail("A@B.COM"));
        assertThrows(IllegalArgumentException.class, () -> c.setEmail("not-an-email"));
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("abc"));
    }

    @Test void passengerRenameAgeAndBirthDateValidation() {
        Passenger p = passenger("P2", "Jane", "Doe");
        p.rename("Janet", "Smith");
        assertEquals("Janet Smith", p.fullName());
        assertEquals(32, p.ageOn(LocalDate.of(2030, 5, 1)));
        assertThrows(IllegalArgumentException.class, () -> p.setBirthDate(LocalDate.now().plusDays(1)));
        assertThrows(IllegalArgumentException.class, () -> p.ageOn(LocalDate.of(1990, 1, 1)));
    }

    @Test void countryCityAirportAndAirlineValidationAndBehaviours() {
        Country c = new Country("BY", "Belarus", "+375");
        assertTrue(c.matches("by")); c.rename("Republic of Belarus");
        assertEquals("Republic of Belarus", c.getName());
        assertThrows(IllegalArgumentException.class, () -> new Country("BLR", "Bad", "+1"));
        City city = new City("Minsk", c, "Europe/Minsk");
        assertEquals("Minsk, Republic of Belarus", city.displayName());
        assertThrows(Exception.class, () -> new City("Bad", c, "Not/AZone"));
        Airport airport = new Airport("MSQ", "Minsk Airport", city);
        assertTrue(airport.serves("minsk")); airport.rename("National Airport");
        assertEquals("National Airport", airport.getName());
        Airline airline = new Airline("LO", "LOT", "help@lot.com");
        assertTrue(airline.hasCode("lo")); airline.rename("LOT Polish Airlines");
        assertThrows(IllegalArgumentException.class, () -> airline.setSupportEmail("bad"));
    }

    @Test void seatsAndAircraftEnforceInventoryRules() {
        Aircraft a = new Aircraft("REG-1", "A320");
        Seat seat = new Seat("1A", SeatClass.ECONOMY, true);
        a.addSeat(seat); assertEquals(1, a.availableSeats());
        assertTrue(seat.isWindow()); seat.reserve(); assertFalse(seat.available());
        assertThrows(IllegalStateException.class, seat::reserve);
        seat.release(); assertTrue(seat.available());
        assertThrows(IllegalStateException.class, seat::release);
        assertThrows(IllegalArgumentException.class, () -> a.addSeat(new Seat("1A", SeatClass.BUSINESS, false)));
        assertThrows(IllegalArgumentException.class, () -> new Seat("bad", SeatClass.ECONOMY, false));
    }

    @Test void flightRescheduleStatusAndDurationRules() {
        Airport from = new Airport("MSQ", "Minsk", minsk());
        Airport to = new Airport("WAW", "Warsaw", new City("Warsaw", new Country("PL", "Poland", "+48"), "Europe/Warsaw"));
        Aircraft plane = new Aircraft("REG-2", "B737");
        Flight f = new Flight("LO100", new Airline("LO", "LOT", "help@lot.com"), from, to, plane,
                LocalDateTime.of(2030, 1, 1, 10, 0), LocalDateTime.of(2030, 1, 1, 12, 0));
        assertEquals(120, f.durationMinutes());
        f.reschedule(LocalDateTime.of(2030, 1, 1, 11, 0), LocalDateTime.of(2030, 1, 1, 14, 0));
        assertEquals(180, f.durationMinutes());
        f.setStatus(FlightStatus.CANCELLED); assertFalse(f.bookable());
        assertThrows(IllegalStateException.class, () -> f.setStatus(FlightStatus.SCHEDULED));
        LocalDateTime invalidTime = LocalDateTime.of(2030, 1, 1, 10, 0);
        assertThrows(IllegalArgumentException.class,
            () -> f.reschedule(invalidTime, invalidTime));
    }

    @Test void hotelRoomAmenitiesAndStatusTransitions() {
        HotelRoom room = new HotelRoom("201", RoomType.DOUBLE, 2);
        room.addAmenity(Amenity.WIFI); assertTrue(room.getAmenities().contains(Amenity.WIFI));
        assertTrue(room.accommodates(2)); assertFalse(room.accommodates(3));
        room.removeAmenity(Amenity.WIFI);
        assertThrows(IllegalArgumentException.class, () -> room.removeAmenity(Amenity.WIFI));
        room.reserve(); assertThrows(IllegalStateException.class, room::reserve);
        assertThrows(IllegalStateException.class, room::takeOutOfService);
        room.release(); room.takeOutOfService(); assertFalse(room.available());
    }

    @Test void hotelAndSearchCriteriaWorkWithCityAndRating() {
        Hotel hotel = new Hotel("H2", "Central", new Address("2 Main", "Minsk", "Belarus", "220001"), HotelCategory.FOUR_STAR);
        hotel.addRoom(new HotelRoom("12", RoomType.SINGLE, 1));
        hotel.addRate(new HotelRate("STD", new BigDecimal("50"), "USD", LocalDate.of(2030,1,1), LocalDate.of(2030,12,31)));
        hotel.rate(4.5);
        HotelSearchCriteria criteria = new HotelSearchCriteria("Minsk", LocalDate.of(2030,2,1), LocalDate.of(2030,2,4), 1, 4.0);
        assertTrue(criteria.matches(hotel)); assertEquals(3, criteria.nights());
        assertFalse(new HotelSearchCriteria("Minsk", LocalDate.of(2030,2,1), LocalDate.of(2030,2,4), 1, 5.0).matches(hotel));
        assertThrows(IllegalArgumentException.class, () -> hotel.rate(6));
        assertThrows(IllegalArgumentException.class, () -> hotel.addRoom(new HotelRoom("12", RoomType.SINGLE, 1)));
    }

    @Test void vehicleAndRentalLifecycleAndCost() {
        Vehicle v = new Vehicle("CAR-1", VehicleType.SUV, 5, "Toyota", "RAV4");
        assertTrue(v.fits(4)); assertFalse(v.fits(6)); v.rent();
        assertThrows(IllegalStateException.class, v::rent);
        assertThrows(IllegalStateException.class, v::scheduleMaintenance);
        v.returnVehicle(); v.scheduleMaintenance(); assertFalse(v.available());
        Vehicle car = new Vehicle("CAR-2", VehicleType.COMPACT, 4, "Honda", "Fit");
        CarRental rental = new CarRental("CR1", car, LocalDate.of(2030,3,1), LocalDate.of(2030,3,4), new BigDecimal("25"));
        assertEquals(new BigDecimal("75"), rental.calculateCost());
        assertTrue(rental.includes(LocalDate.of(2030,3,2)));
    }

    @Test void packageDestinationAndItineraryBehaviours() {
        City city = minsk(); Destination d = new Destination("D1", "Minsk", "Capital city", city);
        assertEquals("Minsk - Minsk, Belarus", d.displayLocation()); d.feature(); assertTrue(d.isFeatured()); d.removeFeature();
        TravelPackage pack = new TravelPackage("PK1", "City break", new BigDecimal("100"), 5);
        pack.addDestination(d); pack.reservePlaces(2); assertEquals(3, pack.getAvailablePlaces());
        assertEquals(new BigDecimal("300"), pack.priceFor(3)); pack.releasePlaces(1);
        assertThrows(IllegalArgumentException.class, () -> pack.reservePlaces(10));
        Itinerary it = new Itinerary("I1", LocalDate.of(2030,4,1), LocalDate.of(2030,4,3));
        it.addActivity("Museum"); assertEquals(3, it.durationDays()); assertTrue(it.removeActivity("Museum"));
        assertThrows(IllegalArgumentException.class, () -> it.setDates(LocalDate.of(2030,4,4), LocalDate.of(2030,4,3)));
    }

    @Test void bookingPassengerManifestAndSearchBehaviours() {
        Passenger p = passenger("P3", "Alice", "Jones");
        PassengerManifest manifest = new PassengerManifest(); manifest.add(p);
        assertEquals(1, manifest.size()); assertThrows(IllegalArgumentException.class, () -> manifest.add(p));
        assertTrue(manifest.remove("P3")); assertEquals(0, manifest.size());
        Booking b = new Booking("B3", p); b.addItem("Hotel");
        assertTrue(new BookingSearch("alice", BookingStatus.PENDING).matches(b));
        b.confirm(); assertFalse(new BookingSearch("alice", BookingStatus.PENDING).matches(b));
        assertTrue(new BookingSearch(null, BookingStatus.CONFIRMED).matches(b));
    }

    @Test void invoiceAndCouponLifecycle() {
        Invoice invoice = new Invoice("INV1", "B4", new BigDecimal("200"), LocalDate.of(2030,5,1));
        assertTrue(invoice.overdue(LocalDate.of(2030,5,2)));
        invoice.extendDueDate(LocalDate.of(2030,5,10)); assertFalse(invoice.overdue(LocalDate.of(2030,5,2)));
        invoice.settle(); assertFalse(invoice.overdue(LocalDate.of(2030,6,1)));
        assertThrows(IllegalStateException.class, invoice::settle);
        Coupon coupon = new Coupon("SAVE", CouponType.FIXED, new BigDecimal("15"), LocalDate.of(2030,12,31), 1);
        assertEquals(new BigDecimal("15"), coupon.discount(new BigDecimal("50"), LocalDate.of(2030,1,1)));
        coupon.consume(); assertFalse(coupon.validOn(LocalDate.of(2030,1,1)));
        assertThrows(IllegalStateException.class, coupon::consume);
    }

    @Test void notificationReviewAndBaggageBehaviours() {
        Notification n = new Notification("user@example.com", "Booking confirmed");
        assertTrue(n.isUnread()); n.updateMessage("Flight confirmed"); n.markRead(); assertFalse(n.isUnread());
        Review review = new Review("Alex", 5, "Excellent", LocalDate.of(2030,1,1));
        assertTrue(review.isPositive()); review.editComment("Very good");
        assertThrows(IllegalArgumentException.class, () -> review.editComment(" "));
        Baggage bag = new Baggage("TAG1", 18, 23); assertFalse(bag.isOverLimit());
        bag.setWeight(20); bag.checkIn(); assertThrows(IllegalStateException.class, bag::checkIn);
        assertThrows(IllegalArgumentException.class, () -> bag.setWeight(24));
    }

    @Test void transferVisaCancellationAndAvailabilityRules() {
        Transfer t = new Transfer("T1", "Airport", "Hotel", LocalDateTime.of(2030,1,1,10,0), new BigDecimal("30"));
        t.assignDriver(); assertTrue(t.isAssigned()); assertThrows(IllegalStateException.class, t::assignDriver);
        t.changeFare(new BigDecimal("35"));
        VisaRequirement visa = new VisaRequirement("Zimbabwe", "Poland", true, 90);
        assertTrue(visa.requiresVisa()); assertTrue(visa.documentMeetsValidity(100)); visa.updateValidityDays(120); assertFalse(visa.documentMeetsValidity(100));
        CancellationPolicy policy = new CancellationPolicy(24, new BigDecimal("10"));
        assertTrue(policy.isFree(LocalDateTime.of(2030,1,3,10,0), LocalDateTime.of(2030,1,1,10,0)));
        assertEquals(new BigDecimal("10.00"), policy.fee(new BigDecimal("100")));
        AvailabilityCalendar calendar = new AvailabilityCalendar(); LocalDate day = LocalDate.of(2030,1,1);
        calendar.setCapacity(day, 4); assertTrue(calendar.hasCapacity(day, 3)); calendar.allocate(day, 3);
        assertEquals(1, calendar.remaining(day)); assertThrows(IllegalStateException.class, () -> calendar.allocate(day, 2));
    }

    @Test void bookingAndPaymentServicesHandleMissingRecordsAndRefundRules() {
        BookingService bookings = new BookingService();
        assertThrows(BookingNotFoundException.class, () -> bookings.find("absent"));
        PaymentService payments = new PaymentService();
        assertThrows(PaymentFailedException.class, () -> payments.get("missing"));
        Payment p = new Payment("P-55", "B-55", new BigDecimal("20"), PaymentMethod.CARD);
        payments.register(p); payments.charge("P-55", true); payments.refund("P-55");
        assertEquals(PaymentStatus.REFUNDED, p.getStatus());
        assertThrows(RefundNotAllowedException.class, () -> payments.refund("P-55"));
    }
}
