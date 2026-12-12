package com.travelbooking.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class HotelSearchCriteriaTest {

    private HotelSearchCriteria createCriteria() {
        return new HotelSearchCriteria(
                "Minsk",
                LocalDate.of(2026, 12, 20),
                LocalDate.of(2026, 12, 25),
                2,
                4.0
        );
    }

    @Test
    void shouldReturnSearchCriteriaDetails() {
        HotelSearchCriteria criteria = createCriteria();

        assertEquals("Minsk", criteria.getCity());
        assertEquals(LocalDate.of(2026, 12, 20), criteria.getCheckIn());
        assertEquals(LocalDate.of(2026, 12, 25), criteria.getCheckOut());
        assertEquals(2, criteria.getGuests());
        assertEquals(4.0, criteria.getMinimumRating());
    }

    @Test
    void shouldCalculateNumberOfNights() {
        assertEquals(5, createCriteria().nights());
    }

    @Test
    void shouldRejectInvalidSearchCriteria() {
        LocalDate in = LocalDate.of(2026, 12, 20);
        LocalDate out = LocalDate.of(2026, 12, 25);

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria(null, in, out, 2, 4.0));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria(" ", in, out, 2, 4.0));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria("Minsk", null, out, 2, 4.0));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria("Minsk", in, null, 2, 4.0));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria("Minsk", out, in, 2, 4.0));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria("Minsk", in, out, 0, 4.0));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria("Minsk", in, out, 2, -1));

        assertThrows(IllegalArgumentException.class,
                () -> new HotelSearchCriteria("Minsk", in, out, 2, 6));
    }

    @Test
    void shouldRejectNullHotel() {
        assertFalse(createCriteria().matches(null));
    }
}
