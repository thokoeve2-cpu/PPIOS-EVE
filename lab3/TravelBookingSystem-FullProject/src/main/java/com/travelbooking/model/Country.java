package com.travelbooking.model;
public class Country {
 private final String code; private String name,callingCode;
 public Country(String code,String name,String calling){if(code==null||!code.matches("[A-Z]{2}"))throw new IllegalArgumentException("Use 2-letter country code");this.code=code;rename(name);setCallingCode(calling);}
 public void rename(String s){if(s==null||s.isBlank())throw new IllegalArgumentException("Name required");name=s.trim();}
 public void setCallingCode(String s){if(s==null||!s.matches("\\+?[0-9]{1,4}"))throw new IllegalArgumentException("Invalid calling code");callingCode=s;}
 public boolean matches(String s){return s!=null&&code.equalsIgnoreCase(s.trim());}
 public String getName(){return name;} public String getCode(){return code;}
public String getCallingCode() {
    return callingCode;
}
}
