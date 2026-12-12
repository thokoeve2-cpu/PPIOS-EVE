package com.travelbooking;

import com.travelbooking.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HotelTest {

    private Address address() {
        return new Address("Main Street 10", "Minsk", "Belarus", "220000");
    }

    private Hotel hotel() {
        return new Hotel("H001", "Grand Hotel", address(), HotelCategory.FIVE_STAR);
    }

    @Test
    void createsHotelSuccessfully() {
        Hotel hotel = hotel();

        assertEquals("H001", hotel.getId());
        assertEquals("Grand Hotel", hotel.getName());
        assertEquals(0.0, hotel.getRating());
        assertNotNull(hotel.getAddress());
    }

    @Test
    void rejectsNullOrBlankId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Hotel(null, "Grand Hotel", address(), HotelCategory.FIVE_STAR));
        assertThrows(IllegalArgumentException.class,
                () -> new Hotel(" ", "Grand Hotel", address(), HotelCategory.FIVE_STAR));
    }

    @Test
    void rejectsInvalidNameDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Hotel("H001", null, address(), HotelCategory.FIVE_STAR));
        assertThrows(IllegalArgumentException.class,
                () -> new Hotel("H001", " ", address(), HotelCategory.FIVE_STAR));
    }

    @Test
    void rejectsNullAddressOrCategory() {
        assertThrows(NullPointerException.class,
                () -> new Hotel("H001", "Grand Hotel", null, HotelCategory.FIVE_STAR));
        assertThrows(NullPointerException.class,
                () -> new Hotel("H001", "Grand Hotel", address(), null));
    }

    @Test
    void renamesHotelAndTrimsName() {
        Hotel hotel = hotel();

        hotel.rename("  City Hotel  ");

        assertEquals("City Hotel", hotel.getName());
    }

    @Test
    void rejectsInvalidRename() {
        Hotel hotel = hotel();

        assertThrows(IllegalArgumentException.class, () -> hotel.rename(null));
        assertThrows(IllegalArgumentException.class, () -> hotel.rename(" "));
    }

    @Test
    void addsRoomSuccessfully() {
        Hotel hotel = hotel();
        HotelRoom room = new HotelRoom("101", RoomType.DOUBLE, 2);

        hotel.addRoom(room);

        assertEquals(1, hotel.availableRooms(2));
        assertEquals(1, hotel.findRooms(2).size());
    }

    @Test
    void rejectsNullRoom() {
        Hotel hotel = hotel();

        assertThrows(IllegalArgumentException.class, () -> hotel.addRoom(null));
    }

    @Test
    void rejectsDuplicateRoomNumber() {
        Hotel hotel = hotel();
        hotel.addRoom(new HotelRoom("101", RoomType.DOUBLE, 2));

        assertThrows(IllegalArgumentException.class,
                () -> hotel.addRoom(new HotelRoom("101", RoomType.SINGLE, 1)));
    }

    @Test
    void addsRateSuccessfully() {
        Hotel hotel = hotel();
        HotelRate rate = new HotelRate(
                "RATE1",
                new java.math.BigDecimal("100"),
                "USD",
                java.time.LocalDate.of(2026, 1, 1),
                java.time.LocalDate.of(2026, 12, 31)
        );

        assertDoesNotThrow(() -> hotel.addRate(rate));
    }

    @Test
    void rejectsNullRate() {
        Hotel hotel = hotel();

        assertThrows(IllegalArgumentException.class, () -> hotel.addRate(null));
    }

    @Test
    void rejectsDuplicateRateCode() {
        Hotel hotel = hotel();
        hotel.addRate(new HotelRate(
                "RATE1", new java.math.BigDecimal("100"), "USD",
                java.time.LocalDate.of(2026, 1, 1),
                java.time.LocalDate.of(2026, 12, 31)
        ));

        assertThrows(IllegalArgumentException.class, () -> hotel.addRate(
                new HotelRate(
                        "RATE1", new java.math.BigDecimal("120"), "USD",
                        java.time.LocalDate.of(2026, 1, 1),
                        java.time.LocalDate.of(2026, 12, 31)
                )
        ));
    }

    @Test
    void acceptsRatingsFromZeroToFive() {
        Hotel hotel = hotel();

        hotel.rate(0);
        assertEquals(0, hotel.getRating());

        hotel.rate(5);
        assertEquals(5, hotel.getRating());

        hotel.rate(3.5);
        assertEquals(3.5, hotel.getRating());
    }

    @Test
    void rejectsRatingsOutsideRangeAndNan() {
        Hotel hotel = hotel();

        assertThrows(IllegalArgumentException.class, () -> hotel.rate(-1));
        assertThrows(IllegalArgumentException.class, () -> hotel.rate(5.1));
        assertThrows(IllegalArgumentException.class, () -> hotel.rate(Double.NaN));
    }

    @Test
    void countsOnlyAvailableRoomsThatAccommodateGuests() {
        Hotel hotel = hotel();

        HotelRoom doubleRoom = new HotelRoom("101", RoomType.DOUBLE, 2);
        HotelRoom familyRoom = new HotelRoom("102", RoomType.FAMILY, 5);
        HotelRoom singleRoom = new HotelRoom("103", RoomType.SINGLE, 1);

        hotel.addRoom(doubleRoom);
        hotel.addRoom(familyRoom);
        hotel.addRoom(singleRoom);

        assertEquals(2, hotel.availableRooms(2));
        assertEquals(1, hotel.availableRooms(4));

        familyRoom.reserve();
        assertEquals(1, hotel.availableRooms(2));
    }

    @Test
    void findsRoomsBasedOnGuestCapacityAndAvailability() {
        Hotel hotel = hotel();

        HotelRoom doubleRoom = new HotelRoom("101", RoomType.DOUBLE, 2);
        HotelRoom familyRoom = new HotelRoom("102", RoomType.FAMILY, 5);

        hotel.addRoom(doubleRoom);
        hotel.addRoom(familyRoom);

        assertEquals(2, hotel.findRooms(2).size());
        assertEquals(1, hotel.findRooms(4).size());
        assertTrue(hotel.findRooms(6).isEmpty());

        doubleRoom.reserve();
        assertEquals(1, hotel.findRooms(2).size());
    }

    @Test
    void returnsNoRoomsForInvalidGuestCounts() {
        Hotel hotel = hotel();
        hotel.addRoom(new HotelRoom("101", RoomType.DOUBLE, 2));

        assertEquals(0, hotel.availableRooms(0));
        assertEquals(0, hotel.availableRooms(-1));
        assertTrue(hotel.findRooms(0).isEmpty());
    }
}
