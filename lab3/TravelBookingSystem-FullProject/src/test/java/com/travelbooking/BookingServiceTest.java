package com.travelbooking;

import com.travelbooking.model.*;
import com.travelbooking.service.BookingService;
import com.travelbooking.exception.*;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BookingServiceTest {

    private Passenger createPassenger() {
        ContactInfo contact = new ContactInfo(
                "eve@example.com", "+375291234567");

        return new Passenger(
                "P001", "Eve", "Mutambudzi",
                LocalDate.of(2000, 5, 10), contact);
    }

    private Booking createBooking(String reference) {
        return new Booking(reference, createPassenger());
    }

    @Test
    void createsAndCountsBooking() {
        BookingService service = new BookingService();
        Booking booking = createBooking("B001");

        service.create(booking);

        assertEquals(1, service.count());
        assertSame(booking, service.find("B001"));
    }

    @Test
    void rejectsNullBooking() {
        BookingService service = new BookingService();

        assertThrows(IllegalArgumentException.class,
                () -> service.create(null));
    }

    @Test
    void rejectsDuplicateBookingReference() {
        BookingService service = new BookingService();

        service.create(createBooking("B001"));

        assertThrows(DuplicateBookingException.class,
                () -> service.create(createBooking("B001")));
    }

    @Test
    void rejectsUnknownBookingReference() {
        BookingService service = new BookingService();

        assertThrows(BookingNotFoundException.class,
                () -> service.find("UNKNOWN"));
    }

    @Test
    void confirmsBookingWithPassengerAndItem() {
        BookingService service = new BookingService();
        Booking booking = createBooking("B002");
        booking.addItem("Flight ticket");

        service.create(booking);
        service.confirm("B002");

        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
    }

    @Test
    void rejectsConfirmationWithoutBookingItems() {
        BookingService service = new BookingService();
        Booking booking = createBooking("B003");

        service.create(booking);

        assertThrows(IllegalStateException.class,
                () -> service.confirm("B003"));
    }

    @Test
    void cancelsBooking() {
        BookingService service = new BookingService();
        Booking booking = createBooking("B004");

        service.create(booking);
        service.cancel("B004");

        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
    }

    @Test
    void filtersBookingsByStatus() {
        BookingService service = new BookingService();

        Booking pending = createBooking("B005");
        Booking cancelled = createBooking("B006");

        service.create(pending);
        service.create(cancelled);
        service.cancel("B006");

        assertEquals(1, service.byStatus(BookingStatus.PENDING).size());
        assertEquals(1, service.byStatus(BookingStatus.CANCELLED).size());
        assertTrue(service.byStatus(BookingStatus.CONFIRMED).isEmpty());
    }
}
