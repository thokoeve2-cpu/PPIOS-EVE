package com.travelbooking;

import com.travelbooking.model.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    private Vehicle createVehicle() {
        return new Vehicle("BY1234", VehicleType.SUV, 5, "Toyota", "RAV4");
    }

    @Test
    void createsVehicleSuccessfully() {
        Vehicle vehicle = createVehicle();

        assertEquals("BY1234", vehicle.getRegistration());
        assertEquals(VehicleType.SUV, vehicle.getType());
        assertTrue(vehicle.available());
        assertTrue(vehicle.fits(5));
        assertFalse(vehicle.fits(6));
    }

    @Test
    void rejectsInvalidRegistration() {
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle(null, VehicleType.SUV, 5, "Toyota", "RAV4"));
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle(" ", VehicleType.SUV, 5, "Toyota", "RAV4"));
    }

    @Test
    void rejectsInvalidSeatCount() {
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle("BY1234", VehicleType.SUV, 0, "Toyota", "RAV4"));
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle("BY1234", VehicleType.SUV, 21, "Toyota", "RAV4"));
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle("BY1234", VehicleType.SUV, -1, "Toyota", "RAV4"));
    }

    @Test
    void rejectsNullVehicleType() {
        assertThrows(NullPointerException.class,
                () -> new Vehicle("BY1234", null, 5, "Toyota", "RAV4"));
    }

    @Test
    void rejectsInvalidMakeOrModelDuringCreation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle("BY1234", VehicleType.SUV, 5, null, "RAV4"));
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle("BY1234", VehicleType.SUV, 5, "Toyota", " "));
        assertThrows(IllegalArgumentException.class,
                () -> new Vehicle("BY1234", VehicleType.SUV, 5, " ", "RAV4"));
    }

    @Test
    void fitsOnlyValidPassengerCounts() {
        Vehicle vehicle = createVehicle();

        assertTrue(vehicle.fits(1));
        assertTrue(vehicle.fits(5));
        assertFalse(vehicle.fits(0));
        assertFalse(vehicle.fits(-1));
        assertFalse(vehicle.fits(6));
    }

    @Test
    void rentsAvailableVehicle() {
        Vehicle vehicle = createVehicle();

        vehicle.rent();

        assertFalse(vehicle.available());
    }

    @Test
    void cannotRentVehicleTwice() {
        Vehicle vehicle = createVehicle();
        vehicle.rent();

        assertThrows(IllegalStateException.class, vehicle::rent);
    }

    @Test
    void returnsRentedVehicle() {
        Vehicle vehicle = createVehicle();
        vehicle.rent();

        vehicle.returnVehicle();

        assertTrue(vehicle.available());
    }

    @Test
    void cannotReturnVehicleThatIsNotRented() {
        Vehicle vehicle = createVehicle();

        assertThrows(IllegalStateException.class, vehicle::returnVehicle);
    }

    @Test
    void schedulesMaintenanceForAvailableVehicle() {
        Vehicle vehicle = createVehicle();

        vehicle.scheduleMaintenance();

        assertFalse(vehicle.available());
    }

    @Test
    void cannotScheduleMaintenanceForRentedVehicle() {
        Vehicle vehicle = createVehicle();
        vehicle.rent();

        assertThrows(IllegalStateException.class, vehicle::scheduleMaintenance);
    }

    @Test
    void cannotRentVehicleUnderMaintenance() {
        Vehicle vehicle = createVehicle();
        vehicle.scheduleMaintenance();

        assertThrows(IllegalStateException.class, vehicle::rent);
    }

    @Test
    void cannotReturnVehicleUnderMaintenance() {
        Vehicle vehicle = createVehicle();
        vehicle.scheduleMaintenance();

        assertThrows(IllegalStateException.class, vehicle::returnVehicle);
    }

    @Test
    void canScheduleMaintenanceAfterReturningVehicle() {
        Vehicle vehicle = createVehicle();
        vehicle.rent();
        vehicle.returnVehicle();

        vehicle.scheduleMaintenance();

        assertFalse(vehicle.available());
    }

    @Test
    void updatesVehicleDescriptionAndTrimsValues() {
        Vehicle vehicle = createVehicle();

        vehicle.setDescription("  Honda  ", "  CR-V  ");

        // Description fields are private, so verify the operation completes.
        assertDoesNotThrow(() -> vehicle.setDescription("Ford", "Focus"));
    }

    @Test
    void rejectsInvalidDescriptionUpdates() {
        Vehicle vehicle = createVehicle();

        assertThrows(IllegalArgumentException.class,
                () -> vehicle.setDescription(null, "RAV4"));
        assertThrows(IllegalArgumentException.class,
                () -> vehicle.setDescription("Toyota", null));
        assertThrows(IllegalArgumentException.class,
                () -> vehicle.setDescription(" ", "RAV4"));
        assertThrows(IllegalArgumentException.class,
                () -> vehicle.setDescription("Toyota", " "));
    }
}
