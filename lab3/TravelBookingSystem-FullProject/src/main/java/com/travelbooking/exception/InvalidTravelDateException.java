package com.travelbooking.exception;
public class InvalidTravelDateException extends RuntimeException {
    public InvalidTravelDateException(String message) { super(message == null || message.isBlank() ? "Travel date is invalid" : message); }
    public InvalidTravelDateException() { this("Travel date is invalid"); }
}
