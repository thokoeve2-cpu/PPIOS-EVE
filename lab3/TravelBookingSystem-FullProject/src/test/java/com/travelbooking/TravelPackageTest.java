package com.travelbooking;

import com.travelbooking.model.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TravelPackageTest {

    private TravelPackage createPackage() {
        return new TravelPackage(
                "PKG001", "European Tour", new BigDecimal("500"), 20
        );
    }

    private Destination createDestination() {
        Country country = new Country("BY", "Belarus", "+375");
        City city = new City("Minsk", country, "Europe/Minsk");

        return new Destination(
                "D001", "Minsk", "Capital city of Belarus", city
        );
    }

    @Test
    void createsPackageSuccessfully() {
        TravelPackage travelPackage = createPackage();

        assertEquals("PKG001", travelPackage.getCode());
        assertEquals(20, travelPackage.getAvailablePlaces());
    }

    @Test
    void rejectsInvalidCode() {
        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage(null, "Tour", new BigDecimal("500"), 20));

        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage(" ", "Tour", new BigDecimal("500"), 20));
    }

    @Test
    void rejectsInvalidNumberOfPlaces() {
        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage("PKG001", "Tour", new BigDecimal("500"), 0));

        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage("PKG001", "Tour", new BigDecimal("500"), -1));
    }

    @Test
    void rejectsInvalidTitleDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage("PKG001", null, new BigDecimal("500"), 20));

        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage("PKG001", " ", new BigDecimal("500"), 20));
    }

    @Test
    void rejectsInvalidPriceDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage("PKG001", "Tour", null, 20));

        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage("PKG001", "Tour", BigDecimal.ZERO, 20));

        assertThrows(IllegalArgumentException.class,
                () -> new TravelPackage("PKG001", "Tour", new BigDecimal("-10"), 20));
    }

    @Test
    void renamesPackageAndTrimsTitle() {
        TravelPackage travelPackage = createPackage();

        travelPackage.rename("  Summer Holiday  ");

        assertEquals("Summer Holiday", getTitle(travelPackage));
    }

    private String getTitle(TravelPackage travelPackage) {
        try {
            var field = TravelPackage.class.getDeclaredField("title");
            field.setAccessible(true);
            return (String) field.get(travelPackage);
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
    }

    @Test
    void rejectsInvalidRename() {
        TravelPackage travelPackage = createPackage();

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.rename(null));

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.rename(" "));
    }

    @Test
    void changesPriceSuccessfully() {
        TravelPackage travelPackage = createPackage();

        travelPackage.setPrice(new BigDecimal("750"));

        assertEquals(new BigDecimal("1500"),
                travelPackage.priceFor(2));
    }

    @Test
    void rejectsInvalidPriceUpdates() {
        TravelPackage travelPackage = createPackage();

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.setPrice(null));

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.setPrice(BigDecimal.ZERO));

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.setPrice(new BigDecimal("-5")));
    }

    @Test
    void addsDestinationSuccessfully() {
        TravelPackage travelPackage = createPackage();

        assertDoesNotThrow(() ->
                travelPackage.addDestination(createDestination()));
    }

    @Test
    void rejectsNullDestination() {
        TravelPackage travelPackage = createPackage();

        assertThrows(NullPointerException.class,
                () -> travelPackage.addDestination(null));
    }

    @Test
    void reservesPlacesSuccessfully() {
        TravelPackage travelPackage = createPackage();

        travelPackage.reservePlaces(5);

        assertEquals(15, travelPackage.getAvailablePlaces());
    }

    @Test
    void rejectsInvalidReservations() {
        TravelPackage travelPackage = createPackage();

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.reservePlaces(0));

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.reservePlaces(-1));

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.reservePlaces(21));
    }

    @Test
    void allowsReservingAllRemainingPlaces() {
        TravelPackage travelPackage = createPackage();

        travelPackage.reservePlaces(20);

        assertEquals(0, travelPackage.getAvailablePlaces());
    }

    @Test
    void releasesPlacesSuccessfully() {
        TravelPackage travelPackage = createPackage();

        travelPackage.reservePlaces(5);
        travelPackage.releasePlaces(3);

        assertEquals(18, travelPackage.getAvailablePlaces());
    }

    @Test
    void rejectsInvalidPlaceRelease() {
        TravelPackage travelPackage = createPackage();

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.releasePlaces(0));

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.releasePlaces(-2));
    }

    @Test
    void calculatesPriceForMultiplePeople() {
        TravelPackage travelPackage = createPackage();

        assertEquals(new BigDecimal("500"),
                travelPackage.priceFor(1));

        assertEquals(new BigDecimal("1500"),
                travelPackage.priceFor(3));
    }

    @Test
    void rejectsInvalidPeopleCount() {
        TravelPackage travelPackage = createPackage();

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.priceFor(0));

        assertThrows(IllegalArgumentException.class,
                () -> travelPackage.priceFor(-1));
    }
}
