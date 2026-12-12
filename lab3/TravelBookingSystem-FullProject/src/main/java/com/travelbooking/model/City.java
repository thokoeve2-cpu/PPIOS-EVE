package com.travelbooking.model;
public class City {
 private final String name; private final Country country; private String timeZone;
 public City(String name,Country country,String zone){if(name==null||name.isBlank())throw new IllegalArgumentException("City required");this.name=name.trim();this.country=java.util.Objects.requireNonNull(country);setTimeZone(zone);}
 public void setTimeZone(String z){java.time.ZoneId.of(z);timeZone=z;}
 public String displayName(){return name+", "+country.getName();}
 public String getName(){return name;} public Country getCountry(){return country;}
public String getTimeZone() {
    return timeZone;
}}
