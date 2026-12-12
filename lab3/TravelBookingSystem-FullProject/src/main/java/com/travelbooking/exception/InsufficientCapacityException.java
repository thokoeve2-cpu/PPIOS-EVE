package com.travelbooking.exception;
public class InsufficientCapacityException extends RuntimeException {
    public InsufficientCapacityException(String message) { super(message == null || message.isBlank() ? "There is not enough capacity" : message); }
    public InsufficientCapacityException() { this("There is not enough capacity"); }
}
