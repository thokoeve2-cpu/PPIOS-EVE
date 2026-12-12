package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class InvoiceTest {

    private Invoice createInvoice() {
        return new Invoice(
                "INV-001",
                "BOOK-001",
                new BigDecimal("500.00"),
                LocalDate.of(2026, 12, 20)
        );
    }

    @Test
    void shouldReturnInvoiceDetails() {
        Invoice invoice = createInvoice();

        assertEquals("INV-001", invoice.getInvoiceNumber());
        assertEquals("BOOK-001", invoice.getBookingReference());
        assertEquals(new BigDecimal("500.00"), invoice.getTotal());
        assertEquals(LocalDate.of(2026, 12, 20), invoice.getDueDate());
        assertNotNull(invoice.getIssueDate());
        assertFalse(invoice.isSettled());
    }

    @Test
    void shouldExtendDueDate() {
        Invoice invoice = createInvoice();

        invoice.extendDueDate(LocalDate.of(2026, 12, 30));

        assertEquals(LocalDate.of(2026, 12, 30), invoice.getDueDate());
    }

    @Test
    void shouldRejectInvalidDueDateExtensions() {
        Invoice invoice = createInvoice();

        assertThrows(IllegalArgumentException.class,
                () -> invoice.extendDueDate(null));

        assertThrows(IllegalArgumentException.class,
                () -> invoice.extendDueDate(LocalDate.of(2026, 12, 19)));
    }

    @Test
    void shouldRejectExtensionAfterSettlement() {
        Invoice invoice = createInvoice();
        invoice.settle();

        assertThrows(IllegalArgumentException.class,
                () -> invoice.extendDueDate(LocalDate.of(2026, 12, 30)));
    }

    @Test
    void shouldSettleInvoice() {
        Invoice invoice = createInvoice();

        invoice.settle();

        assertTrue(invoice.isSettled());
        assertFalse(invoice.overdue(LocalDate.of(2027, 1, 1)));
    }

    @Test
    void shouldNotAllowSettlingTwice() {
        Invoice invoice = createInvoice();
        invoice.settle();

        assertThrows(IllegalStateException.class, invoice::settle);
    }

    @Test
    void shouldDetectOverdueInvoice() {
        Invoice invoice = createInvoice();

        assertTrue(invoice.overdue(LocalDate.of(2026, 12, 21)));
    }

    @Test
    void shouldNotBeOverdueOnOrBeforeDueDate() {
        Invoice invoice = createInvoice();

        assertFalse(invoice.overdue(LocalDate.of(2026, 12, 20)));
        assertFalse(invoice.overdue(LocalDate.of(2026, 12, 19)));
    }

    @Test
    void shouldHandleNullDateInOverdueCheck() {
        Invoice invoice = createInvoice();

        assertFalse(invoice.overdue(null));
    }

    @Test
    void shouldRejectInvalidInvoiceDetails() {
        assertThrows(IllegalArgumentException.class,
                () -> new Invoice(null, "BOOK-001",
                        BigDecimal.ONE, LocalDate.now()));

        assertThrows(IllegalArgumentException.class,
                () -> new Invoice("INV-002", " ",
                        BigDecimal.ONE, LocalDate.now()));

        assertThrows(IllegalArgumentException.class,
                () -> new Invoice("INV-003", "BOOK-001",
                        new BigDecimal("-1"), LocalDate.now()));

        assertThrows(IllegalArgumentException.class,
                () -> new Invoice("INV-004", "BOOK-001",
                        BigDecimal.ONE, null));
    }
}
