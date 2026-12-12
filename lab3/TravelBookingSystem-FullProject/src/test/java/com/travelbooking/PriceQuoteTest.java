package com.travelbooking;

import com.travelbooking.model.PriceQuote;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PriceQuoteTest {

    @Test
    void createsQuoteWithValidAmounts() {
        PriceQuote quote = new PriceQuote(
                new BigDecimal("100.00"),
                new BigDecimal("15.00"),
                new BigDecimal("5.00")
        );

        assertEquals(new BigDecimal("120.00"), quote.total());
    }

    @Test
    void acceptsZeroAmounts() {
        PriceQuote quote = new PriceQuote(
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        assertEquals(BigDecimal.ZERO, quote.total());
    }

    @Test
    void rejectsNullConstructorValues() {
        assertThrows(IllegalArgumentException.class,
                () -> new PriceQuote(null, BigDecimal.ZERO, BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class,
                () -> new PriceQuote(BigDecimal.ZERO, null, BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class,
                () -> new PriceQuote(BigDecimal.ZERO, BigDecimal.ZERO, null));
    }

    @Test
    void rejectsNegativeConstructorValues() {
        assertThrows(IllegalArgumentException.class,
                () -> new PriceQuote(BigDecimal.valueOf(-1), BigDecimal.ZERO, BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class,
                () -> new PriceQuote(BigDecimal.ZERO, BigDecimal.valueOf(-1), BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class,
                () -> new PriceQuote(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.valueOf(-1)));
    }

    @Test
    void calculatesTotalCorrectly() {
        PriceQuote quote = new PriceQuote(
                new BigDecimal("250.00"),
                new BigDecimal("30.00"),
                new BigDecimal("20.00")
        );

        assertEquals(new BigDecimal("300.00"), quote.total());
    }

    @Test
    void updatesTaxes() {
        PriceQuote quote = new PriceQuote(
                new BigDecimal("100.00"),
                new BigDecimal("10.00"),
                new BigDecimal("5.00")
        );

        quote.updateTaxes(new BigDecimal("25.00"));

        assertEquals(new BigDecimal("130.00"), quote.total());
    }

    @Test
    void rejectsInvalidTaxUpdates() {
        PriceQuote quote = new PriceQuote(
                BigDecimal.TEN, BigDecimal.ONE, BigDecimal.ONE
        );

        assertThrows(IllegalArgumentException.class,
                () -> quote.updateTaxes(null));

        assertThrows(IllegalArgumentException.class,
                () -> quote.updateTaxes(BigDecimal.valueOf(-1)));
    }

    @Test
    void updatesFees() {
        PriceQuote quote = new PriceQuote(
                new BigDecimal("100.00"),
                new BigDecimal("10.00"),
                new BigDecimal("5.00")
        );

        quote.updateFees(new BigDecimal("15.00"));

        assertEquals(new BigDecimal("125.00"), quote.total());
    }

    @Test
    void rejectsInvalidFeeUpdates() {
        PriceQuote quote = new PriceQuote(
                BigDecimal.TEN, BigDecimal.ONE, BigDecimal.ONE
        );

        assertThrows(IllegalArgumentException.class,
                () -> quote.updateFees(null));

        assertThrows(IllegalArgumentException.class,
                () -> quote.updateFees(BigDecimal.valueOf(-1)));
    }

    @Test
    void acceptsZeroTaxAndFeeUpdates() {
        PriceQuote quote = new PriceQuote(
                new BigDecimal("100.00"),
                new BigDecimal("10.00"),
                new BigDecimal("5.00")
        );

        quote.updateTaxes(BigDecimal.ZERO);
        quote.updateFees(BigDecimal.ZERO);

        assertEquals(new BigDecimal("100.00"), quote.total());
    }
}
