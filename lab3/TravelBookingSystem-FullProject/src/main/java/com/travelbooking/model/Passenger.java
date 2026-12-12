package com.travelbooking.model;
import java.time.*;import java.util.Objects;
public class Passenger {
 private final String id; private String firstName,lastName; private LocalDate birthDate; private final ContactInfo contact;
 public Passenger(String id,String first,String last,LocalDate birth,ContactInfo contact){this.id=req(id);this.contact=Objects.requireNonNull(contact);rename(first,last);setBirthDate(birth);}
 private static String req(String s){if(s==null||s.isBlank())throw new IllegalArgumentException("Required text missing");return s.trim();}
 public void rename(String f,String l){firstName=req(f);lastName=req(l);}
 public void setBirthDate(LocalDate d){if(d==null||d.isAfter(LocalDate.now()))throw new IllegalArgumentException("Invalid birth date");birthDate=d;}
 public int ageOn(LocalDate date){if(date==null||date.isBefore(birthDate))throw new IllegalArgumentException("Invalid age date");return Period.between(birthDate,date).getYears();}
 public String fullName(){return firstName+" "+lastName;}
 public String getId(){return id;} public ContactInfo getContact(){return contact;}
}
