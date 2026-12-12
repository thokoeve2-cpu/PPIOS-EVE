package com.travelbooking;

import com.travelbooking.model.HotelRate;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class HotelRateTest {

    private final LocalDate start = LocalDate.of(2026, 6, 1);
    private final LocalDate end = LocalDate.of(2026, 6, 10);

    private HotelRate createRate() {
        return new HotelRate(
                "RATE01",
                new BigDecimal("100.00"),
                "USD",
                start,
                end
        );
    }

    @Test
    void createsRateWithValidDetails() {
        HotelRate rate = createRate();

        assertEquals("RATE01", rate.getCode());
        assertEquals("USD", rate.getCurrency());
        assertEquals(new BigDecimal("100.00"), rate.getNightlyPrice());
    }

    @Test
    void rejectsInvalidRateDetails() {
        assertThrows(IllegalArgumentException.class,
                () -> new HotelRate("", BigDecimal.TEN, "USD", start, end));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelRate("R1", null, "USD", start, end));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelRate("R1", BigDecimal.ZERO, "USD", start, end));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelRate("R1", BigDecimal.TEN, "US", start, end));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelRate("R1", BigDecimal.TEN, "USD", null, end));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelRate("R1", BigDecimal.TEN, "USD", end, start));
    }

    @Test
    void changesNightlyPrice() {
        HotelRate rate = createRate();

        rate.changePrice(new BigDecimal("150.00"));

        assertEquals(new BigDecimal("150.00"), rate.getNightlyPrice());
    }

    @Test
    void rejectsInvalidPriceChanges() {
        HotelRate rate = createRate();

        assertThrows(IllegalArgumentException.class,
                () -> rate.changePrice(null));

        assertThrows(IllegalArgumentException.class,
                () -> rate.changePrice(BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class,
                () -> rate.changePrice(BigDecimal.valueOf(-10)));
    }

    @Test
    void appliesOnStartAndEndDates() {
        HotelRate rate = createRate();

        assertTrue(rate.applies(start));
        assertTrue(rate.applies(end));
    }

    @Test
    void appliesInsideDateRange() {
        HotelRate rate = createRate();

        assertTrue(rate.applies(LocalDate.of(2026, 6, 5)));
    }

    @Test
    void doesNotApplyOutsideDateRange() {
        HotelRate rate = createRate();

        assertFalse(rate.applies(LocalDate.of(2026, 5, 31)));
        assertFalse(rate.applies(LocalDate.of(2026, 6, 11)));
        assertFalse(rate.applies(null));
    }

    @Test
    void calculatesTotalForMultipleNights() {
        HotelRate rate = createRate();

        assertEquals(
                new BigDecimal("300.00"),
                rate.total(3)
        );
    }

    @Test
    void rejectsInvalidNightCounts() {
        HotelRate rate = createRate();

        assertThrows(IllegalArgumentException.class,
                () -> rate.total(0));

        assertThrows(IllegalArgumentException.class,
                () -> rate.total(-1));
    }
}
