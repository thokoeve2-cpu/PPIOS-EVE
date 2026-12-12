package com.travelbooking.exception;
public class PassengerNotFoundException extends RuntimeException {
    public PassengerNotFoundException(String message) { super(message == null || message.isBlank() ? "Passenger could not be found" : message); }
    public PassengerNotFoundException() { this("Passenger could not be found"); }
}
