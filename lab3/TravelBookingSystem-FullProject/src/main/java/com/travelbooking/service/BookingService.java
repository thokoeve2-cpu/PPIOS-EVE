package com.travelbooking.service;
import com.travelbooking.model.*;import com.travelbooking.exception.*;import java.util.*;
public class BookingService {
 private final Map<String,Booking> bookings=new LinkedHashMap<>();
 public void create(Booking b){if(b==null)throw new IllegalArgumentException("Booking required");if(bookings.containsKey(b.getReference()))throw new DuplicateBookingException();bookings.put(b.getReference(),b);}
 public Booking find(String ref){Booking b=bookings.get(ref);if(b==null)throw new BookingNotFoundException();return b;}
 public void confirm(String ref){Booking b=find(ref);if(b.getPassengers().isEmpty())throw new PassengerNotFoundException();b.confirm();}
 public void cancel(String ref){find(ref).cancel();}
 public List<Booking> byStatus(BookingStatus status){return bookings.values().stream().filter(b->b.getStatus()==status).toList();}
 public int count(){return bookings.size();}
}
