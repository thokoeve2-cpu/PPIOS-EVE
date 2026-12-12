package com.travelbooking.model;
import java.math.*;import java.time.*;
public class CarRental {
 private final String rentalId; private final Vehicle vehicle; private final LocalDate pickupDate,returnDate; private BigDecimal dailyRate;
 public CarRental(String id,Vehicle v,LocalDate pickup,LocalDate ret,BigDecimal rate){if(id==null||id.isBlank()||pickup==null||ret==null||!ret.isAfter(pickup)||rate==null||rate.signum()<=0)throw new IllegalArgumentException("Invalid rental");rentalId=id;vehicle=java.util.Objects.requireNonNull(v);pickupDate=pickup;returnDate=ret;dailyRate=rate;}
 public BigDecimal calculateCost(){long days=java.time.temporal.ChronoUnit.DAYS.between(pickupDate,returnDate);return dailyRate.multiply(BigDecimal.valueOf(days));}
 public boolean includes(LocalDate d){return d!=null&&!d.isBefore(pickupDate)&&d.isBefore(returnDate);}
 public Vehicle getVehicle(){return vehicle;} public String getRentalId(){return rentalId;}
}
