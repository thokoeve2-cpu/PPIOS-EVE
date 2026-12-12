package com.travelbooking.model;
public class Vehicle {
 private final String registration; private final VehicleType type; private int seats; private VehicleStatus status=VehicleStatus.AVAILABLE; private String make,model;
 public Vehicle(String reg,VehicleType type,int seats,String make,String model){if(reg==null||reg.isBlank()||seats<1||seats>20)throw new IllegalArgumentException("Invalid vehicle");registration=reg;this.type=java.util.Objects.requireNonNull(type);this.seats=seats;setDescription(make,model);}
 public void setDescription(String make,String model){if(make==null||make.isBlank()||model==null||model.isBlank())throw new IllegalArgumentException("Make and model required");this.make=make.trim();this.model=model.trim();}
 public void rent(){if(status!=VehicleStatus.AVAILABLE)throw new IllegalStateException("Vehicle unavailable");status=VehicleStatus.RENTED;}
 public void returnVehicle(){if(status!=VehicleStatus.RENTED)throw new IllegalStateException("Vehicle is not rented");status=VehicleStatus.AVAILABLE;}
 public void scheduleMaintenance(){if(status==VehicleStatus.RENTED)throw new IllegalStateException("Vehicle rented");status=VehicleStatus.MAINTENANCE;}
 public boolean fits(int passengers){return passengers>0&&passengers<=seats;} public boolean available(){return status==VehicleStatus.AVAILABLE;}
 public String getRegistration(){return registration;} public VehicleType getType(){return type;}
 public int getSeats() {
    return seats;
}

public VehicleStatus getStatus() {
    return status;
}

public String getMake() {
    return make;
}

public String getModel() {
    return model;
}
}
