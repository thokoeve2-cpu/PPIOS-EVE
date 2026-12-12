package com.travelbooking.exception;
public class RefundNotAllowedException extends RuntimeException {
    public RefundNotAllowedException(String message) { super(message == null || message.isBlank() ? "Refund is not allowed for this payment" : message); }
    public RefundNotAllowedException() { this("Refund is not allowed for this payment"); }
}
