package com.travelbooking.exception;
public class PaymentFailedException extends RuntimeException {
    public PaymentFailedException(String message) { super(message == null || message.isBlank() ? "Payment could not be completed" : message); }
    public PaymentFailedException() { this("Payment could not be completed"); }
}
