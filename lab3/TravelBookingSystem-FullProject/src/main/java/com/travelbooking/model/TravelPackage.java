package com.travelbooking.model;
import java.math.*;import java.util.*;
public class TravelPackage {
 private final String code; private String title; private final List<Destination> destinations=new ArrayList<>(); private BigDecimal basePrice; private int availablePlaces;
 public TravelPackage(String code,String title,BigDecimal price,int places){if(code==null||code.isBlank()||places<1)throw new IllegalArgumentException("Invalid package");this.code=code;rename(title);setPrice(price);availablePlaces=places;}
 public void rename(String t){if(t==null||t.isBlank())throw new IllegalArgumentException("Title required");title=t.trim();}
 public void setPrice(BigDecimal p){if(p==null||p.signum()<=0)throw new IllegalArgumentException("Price positive");basePrice=p;}
 public void addDestination(Destination d){destinations.add(java.util.Objects.requireNonNull(d));}
 public void reservePlaces(int n){if(n<1||n>availablePlaces)throw new IllegalArgumentException("Insufficient package places");availablePlaces-=n;}
 public void releasePlaces(int n){if(n<1)throw new IllegalArgumentException("Positive places required");availablePlaces+=n;}
 public BigDecimal priceFor(int people){if(people<1)throw new IllegalArgumentException("People required");return basePrice.multiply(BigDecimal.valueOf(people));}
 public int getAvailablePlaces(){return availablePlaces;} public String getCode(){return code;}
 public String getTitle() {
    return title;
}

public List<Destination> getDestinations() {
    return Collections.unmodifiableList(destinations);
}

public BigDecimal getBasePrice() {
    return basePrice;
}
}
