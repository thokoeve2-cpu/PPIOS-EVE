package com.travelbooking.exception;
public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(String message) { super(message == null || message.isBlank() ? "Booking could not be found" : message); }
    public BookingNotFoundException() { this("Booking could not be found"); }
}
