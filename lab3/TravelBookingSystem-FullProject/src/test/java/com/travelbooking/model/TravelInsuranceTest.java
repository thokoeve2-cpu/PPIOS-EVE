package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TravelInsuranceTest {

    private TravelInsurance createInsurance() {
        return new TravelInsurance(
                "POL-001",
                new BigDecimal("250.00"),
                LocalDate.of(2026, 1, 1),
                LocalDate.of(2026, 12, 31)
        );
    }

    @Test
    void shouldReturnPolicyDetails() {
        TravelInsurance insurance = createInsurance();

        assertEquals("POL-001", insurance.getPolicyNumber());
        assertEquals(new BigDecimal("250.00"), insurance.getPremium());
        assertEquals(LocalDate.of(2026, 1, 1), insurance.getStart());
        assertEquals(LocalDate.of(2026, 12, 31), insurance.getEnd());
        assertTrue(insurance.isActive());
    }

    @Test
    void shouldCancelPolicy() {
        TravelInsurance insurance = createInsurance();

        insurance.cancel();

        assertFalse(insurance.isActive());
    }

    @Test
    void shouldCoverDateWithinPolicyPeriod() {
        TravelInsurance insurance = createInsurance();

        assertTrue(insurance.covers(LocalDate.of(2026, 6, 15)));
    }

    @Test
    void shouldCoverStartAndEndDates() {
        TravelInsurance insurance = createInsurance();

        assertTrue(insurance.covers(LocalDate.of(2026, 1, 1)));
        assertTrue(insurance.covers(LocalDate.of(2026, 12, 31)));
    }

    @Test
    void shouldNotCoverDatesOutsidePolicyPeriod() {
        TravelInsurance insurance = createInsurance();

        assertFalse(insurance.covers(LocalDate.of(2025, 12, 31)));
        assertFalse(insurance.covers(LocalDate.of(2027, 1, 1)));
    }

    @Test
    void shouldNotCoverNullDate() {
        TravelInsurance insurance = createInsurance();

        assertFalse(insurance.covers(null));
    }

    @Test
    void shouldNotCoverDateAfterCancellation() {
        TravelInsurance insurance = createInsurance();

        insurance.cancel();

        assertFalse(insurance.covers(LocalDate.of(2026, 6, 15)));
    }

    @Test
    void shouldRejectInvalidPolicyDetails() {
        assertThrows(IllegalArgumentException.class, () ->
                new TravelInsurance(null, BigDecimal.ONE,
                        LocalDate.now(), LocalDate.now()));

        assertThrows(IllegalArgumentException.class, () ->
                new TravelInsurance("POL-002", BigDecimal.ZERO,
                        LocalDate.now(), LocalDate.now()));

        assertThrows(IllegalArgumentException.class, () ->
                new TravelInsurance("POL-003", BigDecimal.ONE,
                        null, LocalDate.now()));

        assertThrows(IllegalArgumentException.class, () ->
                new TravelInsurance("POL-004", BigDecimal.ONE,
                        LocalDate.of(2026, 12, 31),
                        LocalDate.of(2026, 1, 1)));
    }
}
