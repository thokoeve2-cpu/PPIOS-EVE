package com.travelbooking.exception;
public class FlightNotAvailableException extends RuntimeException {
    public FlightNotAvailableException(String message) { super(message == null || message.isBlank() ? "Requested flight is not available" : message); }
    public FlightNotAvailableException() { this("Requested flight is not available"); }
}
