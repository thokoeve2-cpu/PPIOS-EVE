package com.travelbooking.model;
public class Airline {
 private final String code; private String name,supportEmail;
 public Airline(String code,String name,String email){if(code==null||!code.matches("[A-Z0-9]{2,3}"))throw new IllegalArgumentException("Invalid airline code");this.code=code;rename(name);setSupportEmail(email);}
 public void rename(String n){if(n==null||n.isBlank())throw new IllegalArgumentException("Name required");name=n.trim();}
 public void setSupportEmail(String e){if(e==null||!e.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))throw new IllegalArgumentException("Invalid email");supportEmail=e.trim();}
 public boolean hasCode(String s){return code.equalsIgnoreCase(s==null?"":s.trim());}
 public String getCode(){return code;} public String getName(){return name;}
 public String getSupportEmail() {
    return supportEmail;
}
}
