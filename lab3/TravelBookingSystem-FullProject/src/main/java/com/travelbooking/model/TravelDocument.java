package com.travelbooking.model;
import java.time.LocalDate;
public class TravelDocument {
 private final String number,country; private final DocumentType type; private LocalDate expiry;
 public TravelDocument(String number,String country,DocumentType type,LocalDate expiry){if(number==null||number.isBlank()||country==null||country.isBlank())throw new IllegalArgumentException("Document details required");this.number=number.trim();this.country=country.trim();this.type=java.util.Objects.requireNonNull(type);renewUntil(expiry);}
 public void renewUntil(LocalDate date){if(date==null)throw new IllegalArgumentException("Expiry required");expiry=date;}
 public boolean validOn(LocalDate date){return date!=null&&!expiry.isBefore(date);}
 public long daysRemaining(LocalDate date){return java.time.temporal.ChronoUnit.DAYS.between(date,expiry);}
 public String getNumber(){return number;} public DocumentType getType(){return type;}
 public String getCountry() {
    return country;
}

public LocalDate getExpiry() {
    return expiry;
}
}
