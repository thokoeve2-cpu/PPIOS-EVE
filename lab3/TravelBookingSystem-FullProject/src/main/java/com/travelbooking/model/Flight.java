package com.travelbooking.model;
import java.time.*;
public class Flight {
 private final String number; private final Airline airline; private final Airport from,to; private final Aircraft aircraft; private LocalDateTime departure,arrival; private FlightStatus status=FlightStatus.SCHEDULED;
 public Flight(String n,Airline a,Airport f,Airport t,Aircraft plane,LocalDateTime dep,LocalDateTime arr){if(n==null||n.isBlank())throw new IllegalArgumentException("Flight number required");number=n;airline=java.util.Objects.requireNonNull(a);from=java.util.Objects.requireNonNull(f);to=java.util.Objects.requireNonNull(t);aircraft=java.util.Objects.requireNonNull(plane);if(f.getCode().equals(t.getCode()))throw new IllegalArgumentException("Airports must differ");reschedule(dep,arr);}
 public void reschedule(LocalDateTime d,LocalDateTime a){if(d==null||a==null||!a.isAfter(d))throw new IllegalArgumentException("Invalid flight times");departure=d;arrival=a;}
 public void setStatus(FlightStatus s){if(status==FlightStatus.CANCELLED&&s!=FlightStatus.CANCELLED)throw new IllegalStateException("Cancelled flight cannot reopen");status=java.util.Objects.requireNonNull(s);}
 public long durationMinutes(){return Duration.between(departure,arrival).toMinutes();}
 public boolean bookable(){return status!=FlightStatus.CANCELLED&&status!=FlightStatus.ARRIVED;}
 public boolean routeIs(String f,String t){return from.getCode().equalsIgnoreCase(f)&&to.getCode().equalsIgnoreCase(t);}
 public String getNumber(){return number;} public FlightStatus getStatus(){return status;} public Aircraft getAircraft(){return aircraft;} public LocalDateTime getDeparture(){return departure;}
public Airline getAirline() {
    return airline;
}

public Airport getFrom() {
    return from;
}

public Airport getTo() {
    return to;
}

public LocalDateTime getArrival() {
    return arrival;
}}
