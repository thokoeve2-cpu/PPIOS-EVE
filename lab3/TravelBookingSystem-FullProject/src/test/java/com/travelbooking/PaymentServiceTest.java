package com.travelbooking;

import com.travelbooking.model.*;
import com.travelbooking.service.PaymentService;
import com.travelbooking.exception.*;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentServiceTest {

    private Payment createPayment(String id) {
        return new Payment(
                id,
                "B001",
                new BigDecimal("150.00"),
                PaymentMethod.CARD
        );
    }

    @Test
    void registersAndRetrievesPayment() {
        PaymentService service = new PaymentService();
        Payment payment = createPayment("P001");

        service.register(payment);

        assertSame(payment, service.get("P001"));
        assertEquals(PaymentStatus.PENDING, payment.getStatus());
    }

    @Test
    void rejectsNullPayment() {
        PaymentService service = new PaymentService();

        assertThrows(IllegalArgumentException.class,
                () -> service.register(null));
    }

    @Test
    void rejectsDuplicatePayment() {
        PaymentService service = new PaymentService();

        service.register(createPayment("P002"));

        assertThrows(IllegalArgumentException.class,
                () -> service.register(createPayment("P002")));
    }

    @Test
    void successfullyChargesPayment() {
        PaymentService service = new PaymentService();
        Payment payment = createPayment("P003");

        service.register(payment);
        service.charge("P003", true);

        assertEquals(PaymentStatus.PAID, payment.getStatus());
    }

    @Test
    void marksPaymentFailedWhenChargeIsRejected() {
        PaymentService service = new PaymentService();
        Payment payment = createPayment("P004");

        service.register(payment);

        assertThrows(PaymentFailedException.class,
                () -> service.charge("P004", false));

        assertEquals(PaymentStatus.FAILED, payment.getStatus());
    }

    @Test
    void rejectsChargeForUnknownPayment() {
        PaymentService service = new PaymentService();

        assertThrows(PaymentFailedException.class,
                () -> service.charge("UNKNOWN", true));
    }

    @Test
    void successfullyRefundsPaidPayment() {
        PaymentService service = new PaymentService();
        Payment payment = createPayment("P005");

        service.register(payment);
        service.charge("P005", true);
        service.refund("P005");

        assertEquals(PaymentStatus.REFUNDED, payment.getStatus());
    }

    @Test
    void rejectsRefundForPendingPayment() {
        PaymentService service = new PaymentService();

        service.register(createPayment("P006"));

        assertThrows(RefundNotAllowedException.class,
                () -> service.refund("P006"));
    }

    @Test
    void rejectsRefundForUnknownPayment() {
        PaymentService service = new PaymentService();

        assertThrows(PaymentFailedException.class,
                () -> service.refund("UNKNOWN"));
    }

    @Test
    void rejectsRetrievalOfUnknownPayment() {
        PaymentService service = new PaymentService();

        assertThrows(PaymentFailedException.class,
                () -> service.get("UNKNOWN"));
    }
}
