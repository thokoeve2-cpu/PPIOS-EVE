package com.travelbooking.model;
import java.util.*;
public class Aircraft {
 private final String registration; private String model; private final List<Seat> seats=new ArrayList<>();
 public Aircraft(String reg,String model){if(reg==null||reg.isBlank())throw new IllegalArgumentException("Registration required");registration=reg.trim();setModel(model);}
 public void setModel(String m){if(m==null||m.isBlank())throw new IllegalArgumentException("Model required");model=m.trim();}
 public void addSeat(Seat s){if(s==null||seats.stream().anyMatch(x->x.getNumber().equals(s.getNumber())))throw new IllegalArgumentException("Invalid or duplicate seat");seats.add(s);}
 public int availableSeats(){return (int)seats.stream().filter(Seat::available).count();}
 public List<Seat> getSeats(){return Collections.unmodifiableList(seats);} public String getRegistration(){return registration;}

 public String getModel() {
    return model;
}
}
