package com.travelbooking.model;
import java.util.*;
public class HotelRoom {
 private final String number; private final RoomType type; private final int capacity; private final Set<Amenity> amenities=EnumSet.noneOf(Amenity.class); private RoomStatus status=RoomStatus.AVAILABLE;
 public HotelRoom(String n,RoomType t,int c){if(n==null||n.isBlank()||c<1||c>12)throw new IllegalArgumentException("Invalid room");number=n.trim();type=Objects.requireNonNull(t);capacity=c;}
 public void addAmenity(Amenity a){amenities.add(Objects.requireNonNull(a));}
 public void removeAmenity(Amenity a){if(!amenities.remove(a))throw new IllegalArgumentException("Amenity absent");}
 public void reserve(){if(status!=RoomStatus.AVAILABLE)throw new IllegalStateException("Room unavailable");status=RoomStatus.RESERVED;}
 public void release(){if(status!=RoomStatus.RESERVED)throw new IllegalStateException("Room not reserved");status=RoomStatus.AVAILABLE;}
 public void takeOutOfService(){if(status==RoomStatus.RESERVED)throw new IllegalStateException("Room reserved");status=RoomStatus.OUT_OF_SERVICE;}
 public boolean accommodates(int guests){return guests>0&&guests<=capacity;} public boolean available(){return status==RoomStatus.AVAILABLE;}
 public String getNumber(){return number;} public RoomType getType(){return type;} public Set<Amenity> getAmenities(){return Collections.unmodifiableSet(amenities);}
}
