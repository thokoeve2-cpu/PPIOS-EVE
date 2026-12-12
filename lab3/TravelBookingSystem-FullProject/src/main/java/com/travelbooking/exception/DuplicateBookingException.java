package com.travelbooking.exception;
public class DuplicateBookingException extends RuntimeException {
    public DuplicateBookingException(String message) { super(message == null || message.isBlank() ? "A booking with this reference already exists" : message); }
    public DuplicateBookingException() { this("A booking with this reference already exists"); }
}
