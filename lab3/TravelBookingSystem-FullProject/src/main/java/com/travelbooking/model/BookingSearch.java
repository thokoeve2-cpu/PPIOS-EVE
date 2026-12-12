package com.travelbooking.model;
   public class BookingSearch {
   private final String passengerName; private final BookingStatus status;
public BookingSearch(String name,BookingStatus status){passengerName=name;this.status=status;}
public boolean matches(Booking b){return b!=null&&(status==null||b.getStatus()==status)&&(passengerName==null||b.getPassengers().stream().anyMatch(p->p.fullName().toLowerCase().contains(passengerName.toLowerCase())));}
  public String getPassengerName() {
    return passengerName;
}

public BookingStatus getStatus() {
    return status;
}
 }
