package com.travelbooking;

import com.travelbooking.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    private Payment createPayment() {
        return new Payment(
                "PAY001", "BOOK001",
                new BigDecimal("250.00"), PaymentMethod.CARD
        );
    }

    @Test
    void createsPaymentSuccessfully() {
        Payment payment = createPayment();

        assertEquals("PAY001", payment.getPaymentId());
        assertEquals(new BigDecimal("250.00"), payment.getAmount());
        assertEquals(PaymentStatus.PENDING, payment.getStatus());
        assertFalse(payment.refundable());
    }

    @Test
    void rejectsNullOrBlankPaymentId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Payment(null, "BOOK001",
                        new BigDecimal("250"), PaymentMethod.CARD));

        assertThrows(IllegalArgumentException.class,
                () -> new Payment(" ", "BOOK001",
                        new BigDecimal("250"), PaymentMethod.CARD));
    }

    @Test
    void rejectsNullOrBlankBookingReference() {
        assertThrows(IllegalArgumentException.class,
                () -> new Payment("PAY001", null,
                        new BigDecimal("250"), PaymentMethod.CARD));

        assertThrows(IllegalArgumentException.class,
                () -> new Payment("PAY001", " ",
                        new BigDecimal("250"), PaymentMethod.CARD));
    }

    @Test
    void rejectsInvalidAmounts() {
        assertThrows(IllegalArgumentException.class,
                () -> new Payment("PAY001", "BOOK001",
                        null, PaymentMethod.CARD));

        assertThrows(IllegalArgumentException.class,
                () -> new Payment("PAY001", "BOOK001",
                        BigDecimal.ZERO, PaymentMethod.CARD));

        assertThrows(IllegalArgumentException.class,
                () -> new Payment("PAY001", "BOOK001",
                        new BigDecimal("-10"), PaymentMethod.CARD));
    }

    @Test
    void rejectsNullPaymentMethod() {
        assertThrows(NullPointerException.class,
                () -> new Payment("PAY001", "BOOK001",
                        new BigDecimal("250"), null));
    }

    @Test
    void marksPendingPaymentAsPaid() {
        Payment payment = createPayment();

        payment.markPaid();

        assertEquals(PaymentStatus.PAID, payment.getStatus());
        assertTrue(payment.refundable());
    }

    @Test
    void cannotMarkPaidPaymentAsPaidAgain() {
        Payment payment = createPayment();
        payment.markPaid();

        assertThrows(IllegalStateException.class, payment::markPaid);
    }

    @Test
    void marksPendingPaymentAsFailed() {
        Payment payment = createPayment();

        payment.markFailed();

        assertEquals(PaymentStatus.FAILED, payment.getStatus());
        assertFalse(payment.refundable());
    }

    @Test
    void cannotMarkFailedPaymentAsFailedAgain() {
        Payment payment = createPayment();
        payment.markFailed();

        assertThrows(IllegalStateException.class, payment::markFailed);
    }

    @Test
    void cannotMarkFailedPaymentAsPaid() {
        Payment payment = createPayment();
        payment.markFailed();

        assertThrows(IllegalStateException.class, payment::markPaid);
    }

    @Test
    void cannotMarkPaidPaymentAsFailed() {
        Payment payment = createPayment();
        payment.markPaid();

        assertThrows(IllegalStateException.class, payment::markFailed);
    }

    @Test
    void refundsPaidPayment() {
        Payment payment = createPayment();
        payment.markPaid();

        payment.refund();

        assertEquals(PaymentStatus.REFUNDED, payment.getStatus());
        assertFalse(payment.refundable());
    }

    @Test
    void cannotRefundPendingPayment() {
        Payment payment = createPayment();

        assertThrows(IllegalStateException.class, payment::refund);
    }

    @Test
    void cannotRefundFailedPayment() {
        Payment payment = createPayment();
        payment.markFailed();

        assertThrows(IllegalStateException.class, payment::refund);
    }

    @Test
    void cannotRefundPaymentTwice() {
        Payment payment = createPayment();
        payment.markPaid();
        payment.refund();

        assertThrows(IllegalStateException.class, payment::refund);
    }
}
