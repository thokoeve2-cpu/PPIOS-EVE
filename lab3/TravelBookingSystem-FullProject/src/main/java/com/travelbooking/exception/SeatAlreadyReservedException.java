package com.travelbooking.exception;
public class SeatAlreadyReservedException extends RuntimeException {
    public SeatAlreadyReservedException(String message) { super(message == null || message.isBlank() ? "The selected seat is already reserved" : message); }
    public SeatAlreadyReservedException() { this("The selected seat is already reserved"); }
}
