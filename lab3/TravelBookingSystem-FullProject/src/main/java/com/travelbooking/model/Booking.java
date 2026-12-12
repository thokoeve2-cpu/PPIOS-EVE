package com.travelbooking.model;
import java.time.*;
import java.util.*;
public class Booking {
 private final String reference; private final Passenger leadPassenger; private final LocalDate createdOn; private BookingStatus status=BookingStatus.PENDING; private final List<Passenger> passengers=new ArrayList<>(); private final List<String> itemDescriptions=new ArrayList<>();
 public Booking(String ref,Passenger lead){if(ref==null||ref.isBlank())throw new IllegalArgumentException("Reference required");reference=ref;leadPassenger=Objects.requireNonNull(lead);createdOn=LocalDate.now();passengers.add(lead);}
 public void addPassenger(Passenger p){if(status!=BookingStatus.PENDING)throw new IllegalStateException("Booking locked");if(passengers.stream().anyMatch(x->x.getId().equals(p.getId())))throw new IllegalArgumentException("Passenger already added");passengers.add(Objects.requireNonNull(p));}
 public void addItem(String item){if(status!=BookingStatus.PENDING)throw new IllegalStateException("Booking locked");if(item==null||item.isBlank())throw new IllegalArgumentException("Item required");itemDescriptions.add(item.trim());}
 public void confirm(){if(status!=BookingStatus.PENDING||itemDescriptions.isEmpty())throw new IllegalStateException("Booking requires items and pending status");status=BookingStatus.CONFIRMED;}
 public void cancel(){if(status==BookingStatus.COMPLETED)throw new IllegalStateException("Completed booking cannot cancel");status=BookingStatus.CANCELLED;}
 public void complete(){if(status!=BookingStatus.CONFIRMED)throw new IllegalStateException("Only confirmed booking completes");status=BookingStatus.COMPLETED;}
 public int passengerCount(){return passengers.size();} public String getReference(){return reference;} public BookingStatus getStatus(){return status;} public List<Passenger> getPassengers(){return List.copyOf(passengers);}
public Passenger getLeadPassenger() {
    return leadPassenger;
}

public LocalDate getCreatedOn() {
    return createdOn;
}

public List<String> getItemDescriptions() {
    return List.copyOf(itemDescriptions);
}
}
