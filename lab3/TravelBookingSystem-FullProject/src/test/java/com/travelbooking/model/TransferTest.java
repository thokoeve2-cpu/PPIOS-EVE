package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TransferTest {

    private Transfer createTransfer() {
        return new Transfer(
                "TR-001",
                "Airport",
                "Hotel",
                LocalDateTime.of(2026, 12, 20, 10, 0),
                new BigDecimal("50.00")
        );
    }

    @Test
    void shouldReturnTransferDetails() {
        Transfer transfer = createTransfer();

        assertEquals("TR-001", transfer.getTransferId());
        assertEquals("Airport", transfer.getPickup());
        assertEquals("Hotel", transfer.getDropoff());
        assertEquals(LocalDateTime.of(2026, 12, 20, 10, 0),
                transfer.getPickupTime());
        assertEquals(new BigDecimal("50.00"), transfer.getFare());
        assertFalse(transfer.isAssigned());
    }

    @Test
    void shouldAssignDriver() {
        Transfer transfer = createTransfer();

        transfer.assignDriver();

        assertTrue(transfer.isAssigned());
    }

    @Test
    void shouldNotAssignDriverTwice() {
        Transfer transfer = createTransfer();
        transfer.assignDriver();

        assertThrows(IllegalStateException.class,
                transfer::assignDriver);
    }

    @Test
    void shouldChangeFare() {
        Transfer transfer = createTransfer();

        transfer.changeFare(new BigDecimal("75.00"));

        assertEquals(new BigDecimal("75.00"), transfer.getFare());
    }

    @Test
    void shouldRejectInvalidFareChanges() {
        Transfer transfer = createTransfer();

        assertThrows(IllegalArgumentException.class,
                () -> transfer.changeFare(null));

        assertThrows(IllegalArgumentException.class,
                () -> transfer.changeFare(BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class,
                () -> transfer.changeFare(new BigDecimal("-10")));
    }

    @Test
    void shouldRejectInvalidTransferDetails() {
        LocalDateTime time = LocalDateTime.now();

        assertThrows(IllegalArgumentException.class,
                () -> new Transfer(null, "Airport", "Hotel",
                        time, BigDecimal.ONE));

        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("TR-002", " ", "Hotel",
                        time, BigDecimal.ONE));

        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("TR-003", "Airport", "",
                        time, BigDecimal.ONE));

        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("TR-004", "Airport", "Hotel",
                        null, BigDecimal.ONE));

        assertThrows(IllegalArgumentException.class,
                () -> new Transfer("TR-005", "Airport", "Hotel",
                        time, BigDecimal.ZERO));
    }
}
