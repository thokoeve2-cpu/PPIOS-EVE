package com.travelbooking.model;
import java.math.*;import java.time.*;
public class Payment {
 private final String paymentId; private final String bookingReference; private final BigDecimal amount; private final PaymentMethod method; private PaymentStatus status=PaymentStatus.PENDING; private final LocalDateTime createdAt=LocalDateTime.now();
 public Payment(String id,String booking,BigDecimal amount,PaymentMethod method){if(id==null||id.isBlank()||booking==null||booking.isBlank()||amount==null||amount.signum()<=0)throw new IllegalArgumentException("Invalid payment");paymentId=id;bookingReference=booking;this.amount=amount;this.method=java.util.Objects.requireNonNull(method);}
 public void markPaid(){if(status!=PaymentStatus.PENDING)throw new IllegalStateException("Payment not pending");status=PaymentStatus.PAID;}
 public void markFailed(){if(status!=PaymentStatus.PENDING)throw new IllegalStateException("Payment not pending");status=PaymentStatus.FAILED;}
 public void refund(){if(status!=PaymentStatus.PAID)throw new IllegalStateException("Only paid payment can refund");status=PaymentStatus.REFUNDED;}
 public boolean refundable(){return status==PaymentStatus.PAID;} public BigDecimal getAmount(){return amount;} public PaymentStatus getStatus(){return status;} public String getPaymentId(){return paymentId;}

public String getBookingReference() {
    return bookingReference;
}

public LocalDateTime getCreatedAt() {
    return createdAt;

}
public PaymentMethod getMethod() {
    return method;
}
}