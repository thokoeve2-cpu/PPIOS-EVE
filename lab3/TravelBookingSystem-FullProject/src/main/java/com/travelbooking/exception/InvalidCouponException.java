package com.travelbooking.exception;
public class InvalidCouponException extends RuntimeException {
    public InvalidCouponException(String message) { super(message == null || message.isBlank() ? "Coupon is invalid or expired" : message); }
    public InvalidCouponException() { this("Coupon is invalid or expired"); }
}
