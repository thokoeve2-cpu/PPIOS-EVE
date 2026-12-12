package com.travelbooking.model;
public class Address {
 private final String street,city,country,postalCode;
 public Address(String street,String city,String country,String postalCode){this.street=req(street);this.city=req(city);this.country=req(country);this.postalCode=req(postalCode);}
 private static String req(String s){if(s==null||s.isBlank())throw new IllegalArgumentException("Address fields are required");return s.trim();}
 public String format(){return street+", "+city+", "+postalCode+", "+country;}
 public boolean isInCity(String value){return value!=null&&city.equalsIgnoreCase(value.trim());}
 public String getCity(){return city;} public String getCountry(){return country;}
}
