package com.travelbooking.exception;
public class HotelNotAvailableException extends RuntimeException {
    public HotelNotAvailableException(String message) { super(message == null || message.isBlank() ? "No suitable hotel room is available" : message); }
    public HotelNotAvailableException() { this("No suitable hotel room is available"); }
}
