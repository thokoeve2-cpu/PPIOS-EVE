package com.travelbooking.model;
public class Seat {
 private final String number; private final SeatClass seatClass; private final boolean window; private boolean occupied;
 public Seat(String n,SeatClass c,boolean w){if(n==null||!n.matches("[1-9][0-9]{0,2}[A-F]"))throw new IllegalArgumentException("Invalid seat number");number=n;seatClass=java.util.Objects.requireNonNull(c);window=w;}
 public void reserve(){if(occupied)throw new IllegalStateException("Seat occupied");occupied=true;}
 public void release(){if(!occupied)throw new IllegalStateException("Seat is free");occupied=false;}
 public boolean available(){return !occupied;} public boolean isWindow(){return window;}
 public String getNumber(){return number;} public SeatClass getSeatClass(){return seatClass;}
}
