package com.travelbooking.model;
 
   public class VisaRequirement {
   private final String nationality,destination; private final boolean required; private int minimumValidityDays;
public VisaRequirement(String nationality,String destination,boolean required,int days){if(nationality==null||destination==null||days<0)throw new IllegalArgumentException("Invalid requirement");this.nationality=nationality;this.destination=destination;this.required=required;minimumValidityDays=days;}
public boolean requiresVisa(){return required;} public void updateValidityDays(int days){if(days<0)throw new IllegalArgumentException("Days cannot be negative");minimumValidityDays=days;} public boolean documentMeetsValidity(long remaining){return remaining>=minimumValidityDays;}
   public String getNationality() {
    return nationality;
}

public String getDestination() {
    return destination;
}

public int getMinimumValidityDays() {
    return minimumValidityDays;
}
}
