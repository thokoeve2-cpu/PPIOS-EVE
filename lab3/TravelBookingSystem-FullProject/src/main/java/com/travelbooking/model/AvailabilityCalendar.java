package com.travelbooking.model;
   import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map; 
   public class AvailabilityCalendar {
   private final Map<LocalDate,Integer> inventory=new HashMap<>();
public void setCapacity(LocalDate date,int count){if(date==null||count<0)throw new IllegalArgumentException("Invalid capacity");inventory.put(date,count);}
public boolean hasCapacity(LocalDate date,int requested){return requested>0&&inventory.getOrDefault(date,0)>=requested;}
public void allocate(LocalDate date,int count){if(!hasCapacity(date,count))throw new IllegalStateException("Capacity unavailable");inventory.put(date,inventory.get(date)-count);}
public int remaining(LocalDate date){return inventory.getOrDefault(date,0);}
   }
