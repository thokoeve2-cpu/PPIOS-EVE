package com.travelbooking.model;
  

   public class Baggage {
   private final String tag; private double weightKg; private final int maxWeightKg; private boolean checkedIn;
public Baggage(String tag,double weight,int max){if(tag==null||tag.isBlank()||weight<=0||max<=0)throw new IllegalArgumentException("Invalid baggage");this.tag=tag;maxWeightKg=max;setWeight(weight);}
public void setWeight(double w){if(w<=0||w>maxWeightKg)throw new IllegalArgumentException("Baggage exceeds limit");weightKg=w;}
public void checkIn(){if(checkedIn)throw new IllegalStateException("Already checked in");checkedIn=true;} public boolean isOverLimit(){return weightKg>maxWeightKg;} public String getTag(){return tag;}
public int getMaxWeightKg() {
    return maxWeightKg;
}

public boolean isCheckedIn() {
    return checkedIn;
}

public double getWeightKg() {
    return weightKg;
}
   }
