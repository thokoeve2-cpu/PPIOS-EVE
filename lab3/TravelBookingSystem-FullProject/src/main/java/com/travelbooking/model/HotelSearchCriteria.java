package com.travelbooking.model;
   import java.time.LocalDate;
   public class HotelSearchCriteria {
   private final String city; private final LocalDate checkIn,checkOut; private final int guests; private final double minimumRating;
public HotelSearchCriteria(String city,LocalDate in,LocalDate out,int guests,double rating){if(city==null||city.isBlank()||in==null||out==null||!out.isAfter(in)||guests<1||rating<0||rating>5)throw new IllegalArgumentException("Invalid hotel search");this.city=city;checkIn=in;checkOut=out;this.guests=guests;minimumRating=rating;}
public boolean matches(Hotel h){return h!=null&&h.getAddress().isInCity(city)&&h.getRating()>=minimumRating;} public long nights(){return java.time.temporal.ChronoUnit.DAYS.between(checkIn,checkOut);}
   public String getCity() {
    return city;
}

public LocalDate getCheckIn() {
    return checkIn;
}

public LocalDate getCheckOut() {
    return checkOut;
}

public int getGuests() {
    return guests;
}

public double getMinimumRating() {
    return minimumRating;
}
}
