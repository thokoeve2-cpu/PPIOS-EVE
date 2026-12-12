package com.travelbooking.model;
import java.util.*;
public class Hotel {
 private final String id; private String name; private final Address address; private final HotelCategory category; private final List<HotelRoom> rooms=new ArrayList<>(); private final List<HotelRate> rates=new ArrayList<>(); private double rating;
 public Hotel(String id,String name,Address address,HotelCategory category){if(id==null||id.isBlank())throw new IllegalArgumentException("ID required");this.id=id;rename(name);this.address=Objects.requireNonNull(address);this.category=Objects.requireNonNull(category);}
 public void rename(String n){if(n==null||n.isBlank())throw new IllegalArgumentException("Name required");name=n.trim();}
 public void addRoom(HotelRoom r){if(r==null||rooms.stream().anyMatch(x->x.getNumber().equals(r.getNumber())))throw new IllegalArgumentException("Duplicate or null room");rooms.add(r);}
 public void addRate(HotelRate r){if(r==null||rates.stream().anyMatch(x->x.getCode().equals(r.getCode())))throw new IllegalArgumentException("Duplicate or null rate");rates.add(r);}
 public void rate(double r){if(r<0||r>5||Double.isNaN(r))throw new IllegalArgumentException("Rating 0..5");rating=r;}
 public int availableRooms(int guests){return (int)rooms.stream().filter(HotelRoom::available).filter(r->r.accommodates(guests)).count();}
 public List<HotelRoom> findRooms(int guests){return rooms.stream().filter(HotelRoom::available).filter(r->r.accommodates(guests)).toList();}
 public String getName(){return name;} public Address getAddress(){return address;} public double getRating(){return rating;} public String getId(){return id;}
public HotelCategory getCategory() {
    return category;
}

public List<HotelRate> getRates() {
    return Collections.unmodifiableList(rates);
}

public List<HotelRoom> getRooms() {
    return Collections.unmodifiableList(rooms);
}
}
