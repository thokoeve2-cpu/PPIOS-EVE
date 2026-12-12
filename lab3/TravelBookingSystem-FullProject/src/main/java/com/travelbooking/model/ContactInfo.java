package com.travelbooking.model;
public class ContactInfo {
 private String email, phone;
 public ContactInfo(String email,String phone){setEmail(email);setPhone(phone);}
 public void setEmail(String v){if(v==null||!v.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))throw new IllegalArgumentException("Invalid email");email=v.trim();}
 public void setPhone(String v){if(v==null||!v.matches("^\\+?[0-9 ()-]{7,20}$"))throw new IllegalArgumentException("Invalid phone");phone=v.trim();}
 public boolean hasEmail(String v){return v!=null&&email.equalsIgnoreCase(v.trim());}
 public String getEmail(){return email;} public String getPhone(){return phone;}
}
