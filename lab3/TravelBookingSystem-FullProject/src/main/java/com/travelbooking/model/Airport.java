package com.travelbooking.model;
public class Airport {
 private final String code; private String name; private final City city;
 public Airport(String code,String name,City city){if(code==null||!code.matches("[A-Z]{3}"))throw new IllegalArgumentException("Airport code must have 3 letters");this.code=code;rename(name);this.city=java.util.Objects.requireNonNull(city);}
 public void rename(String n){if(n==null||n.isBlank())throw new IllegalArgumentException("Name required");name=n.trim();}
 public boolean serves(String cityName){return city.getName().equalsIgnoreCase(cityName==null?"":cityName.trim());}
 public String getCode(){return code;} public City getCity(){return city;} public String getName(){return name;}
}
