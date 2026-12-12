package com.travelbooking;

import com.travelbooking.model.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BookingTest {

    private Passenger createPassenger(String id) {
        return new Passenger(
                id,
                "John",
                "Smith",
                LocalDate.of(1995, 5, 10),
                new ContactInfo("john" + id + "@example.com", "+1234567890")
        );
    }

    private Booking createBooking() {
        return new Booking("BOOK001", createPassenger("P001"));
    }

    @Test
    void createsBookingWithLeadPassenger() {
        Booking booking = createBooking();

        assertEquals("BOOK001", booking.getReference());
        assertEquals(BookingStatus.PENDING, booking.getStatus());
        assertEquals(1, booking.passengerCount());
    }

    @Test
    void rejectsInvalidBookingReference() {
        assertThrows(IllegalArgumentException.class,
                () -> new Booking(null, createPassenger("P001")));

        assertThrows(IllegalArgumentException.class,
                () -> new Booking(" ", createPassenger("P001")));
    }

    @Test
    void rejectsNullLeadPassenger() {
        assertThrows(NullPointerException.class,
                () -> new Booking("BOOK001", null));
    }

    @Test
    void addsAnotherPassenger() {
        Booking booking = createBooking();

        booking.addPassenger(createPassenger("P002"));

        assertEquals(2, booking.passengerCount());
    }

    @Test
    void rejectsDuplicatePassenger() {
        Booking booking = createBooking();

        assertThrows(IllegalArgumentException.class,
                () -> booking.addPassenger(createPassenger("P001")));
    }

    @Test
    void addsBookingItems() {
        Booking booking = createBooking();

        booking.addItem("Flight ticket");
        booking.addItem("Hotel accommodation");

        assertEquals(BookingStatus.PENDING, booking.getStatus());
    }

    @Test
    void rejectsInvalidBookingItems() {
        Booking booking = createBooking();

        assertThrows(IllegalArgumentException.class,
                () -> booking.addItem(null));

        assertThrows(IllegalArgumentException.class,
                () -> booking.addItem(" "));
    }

    @Test
    void confirmsBookingWithItems() {
        Booking booking = createBooking();
        booking.addItem("Flight ticket");

        booking.confirm();

        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
    }

    @Test
    void cannotConfirmBookingWithoutItems() {
        Booking booking = createBooking();

        assertThrows(IllegalStateException.class, booking::confirm);
    }

    @Test
    void cannotConfirmBookingTwice() {
        Booking booking = createBooking();
        booking.addItem("Flight ticket");
        booking.confirm();

        assertThrows(IllegalStateException.class, booking::confirm);
    }

    @Test
    void completesConfirmedBooking() {
        Booking booking = createBooking();
        booking.addItem("Flight ticket");
        booking.confirm();

        booking.complete();

        assertEquals(BookingStatus.COMPLETED, booking.getStatus());
    }

    @Test
    void cannotCompletePendingBooking() {
        Booking booking = createBooking();

        assertThrows(IllegalStateException.class, booking::complete);
    }

    @Test
    void cancelsBooking() {
        Booking booking = createBooking();

        booking.cancel();

        assertEquals(BookingStatus.CANCELLED, booking.getStatus());
    }

    @Test
    void cannotCancelCompletedBooking() {
        Booking booking = createBooking();
        booking.addItem("Flight ticket");
        booking.confirm();
        booking.complete();

        assertThrows(IllegalStateException.class, booking::cancel);
    }

    @Test
    void cannotAddPassengerAfterConfirmation() {
        Booking booking = createBooking();
        booking.addItem("Flight ticket");
        booking.confirm();

        assertThrows(IllegalStateException.class,
                () -> booking.addPassenger(createPassenger("P002")));
    }

    @Test
    void cannotAddItemAfterConfirmation() {
        Booking booking = createBooking();
        booking.addItem("Flight ticket");
        booking.confirm();

        assertThrows(IllegalStateException.class,
                () -> booking.addItem("Hotel"));
    }

    @Test
    void returnsUnmodifiablePassengerList() {
        Booking booking = createBooking();

        assertThrows(UnsupportedOperationException.class,
                () -> booking.getPassengers().add(createPassenger("P002")));
    }
}
