package com.travelbooking.model;
   import java.util.ArrayList;
import java.util.List;
   public class PassengerManifest {
   private final List<Passenger> passengers=new ArrayList<>();
public void add(Passenger p){if(p==null||passengers.stream().anyMatch(x->x.getId().equals(p.getId())))throw new IllegalArgumentException("Duplicate passenger");passengers.add(p);}
public boolean remove(String id){return passengers.removeIf(p->p.getId().equals(id));} public int size(){return passengers.size();} public List<Passenger> snapshot(){return List.copyOf(passengers);}
   }
