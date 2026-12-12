package com.travelbooking;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import com.travelbooking.exception.*;

class ExceptionCoverageTest {

    @Test
    void testsAllExceptionConstructorsAndMessages() {

        assertEquals("Passenger could not be found", new PassengerNotFoundException().getMessage());
        assertEquals("Passenger could not be found", new PassengerNotFoundException(null).getMessage());
        assertEquals("Passenger could not be found", new PassengerNotFoundException(" ").getMessage());
        assertEquals("Custom passenger", new PassengerNotFoundException("Custom passenger").getMessage());

        assertEquals("Coupon is invalid or expired", new InvalidCouponException().getMessage());
        assertEquals("Coupon is invalid or expired", new InvalidCouponException(null).getMessage());
        assertEquals("Coupon is invalid or expired", new InvalidCouponException(" ").getMessage());
        assertEquals("Custom coupon", new InvalidCouponException("Custom coupon").getMessage());

        assertEquals("Requested flight is not available", new FlightNotAvailableException().getMessage());
        assertEquals("Requested flight is not available", new FlightNotAvailableException(null).getMessage());
        assertEquals("Requested flight is not available", new FlightNotAvailableException(" ").getMessage());
        assertEquals("Custom flight", new FlightNotAvailableException("Custom flight").getMessage());

        assertEquals("There is not enough capacity", new InsufficientCapacityException().getMessage());
        assertEquals("There is not enough capacity", new InsufficientCapacityException(null).getMessage());
        assertEquals("There is not enough capacity", new InsufficientCapacityException(" ").getMessage());
        assertEquals("Custom capacity", new InsufficientCapacityException("Custom capacity").getMessage());

        assertEquals("The selected seat is already reserved", new SeatAlreadyReservedException().getMessage());
        assertEquals("The selected seat is already reserved", new SeatAlreadyReservedException(null).getMessage());
        assertEquals("The selected seat is already reserved", new SeatAlreadyReservedException(" ").getMessage());
        assertEquals("Custom seat", new SeatAlreadyReservedException("Custom seat").getMessage());

        assertEquals("Travel document has expired", new DocumentExpiredException().getMessage());
        assertEquals("Travel document has expired", new DocumentExpiredException(null).getMessage());
        assertEquals("Travel document has expired", new DocumentExpiredException(" ").getMessage());
        assertEquals("Custom document", new DocumentExpiredException("Custom document").getMessage());

        assertEquals("No suitable hotel room is available", new HotelNotAvailableException().getMessage());
        assertEquals("No suitable hotel room is available", new HotelNotAvailableException(null).getMessage());
        assertEquals("No suitable hotel room is available", new HotelNotAvailableException(" ").getMessage());
        assertEquals("Custom hotel", new HotelNotAvailableException("Custom hotel").getMessage());

        assertEquals("Travel date is invalid", new InvalidTravelDateException().getMessage());
        assertEquals("Travel date is invalid", new InvalidTravelDateException(null).getMessage());
        assertEquals("Travel date is invalid", new InvalidTravelDateException(" ").getMessage());
        assertEquals("Custom date", new InvalidTravelDateException("Custom date").getMessage());

        assertEquals("Booking could not be found", new BookingNotFoundException().getMessage());
        assertEquals("Booking could not be found", new BookingNotFoundException(null).getMessage());
        assertEquals("Booking could not be found", new BookingNotFoundException(" ").getMessage());
        assertEquals("Custom booking", new BookingNotFoundException("Custom booking").getMessage());

        assertEquals("A booking with this reference already exists", new DuplicateBookingException().getMessage());
        assertEquals("A booking with this reference already exists", new DuplicateBookingException(null).getMessage());
        assertEquals("A booking with this reference already exists", new DuplicateBookingException(" ").getMessage());
        assertEquals("Custom duplicate", new DuplicateBookingException("Custom duplicate").getMessage());

        assertEquals("Payment could not be completed", new PaymentFailedException().getMessage());
        assertEquals("Payment could not be completed", new PaymentFailedException(null).getMessage());
        assertEquals("Payment could not be completed", new PaymentFailedException(" ").getMessage());
        assertEquals("Custom payment", new PaymentFailedException("Custom payment").getMessage());

        assertEquals("Refund is not allowed for this payment", new RefundNotAllowedException().getMessage());
        assertEquals("Refund is not allowed for this payment", new RefundNotAllowedException(null).getMessage());
        assertEquals("Refund is not allowed for this payment", new RefundNotAllowedException(" ").getMessage());
        assertEquals("Custom refund", new RefundNotAllowedException("Custom refund").getMessage());
    }
}
