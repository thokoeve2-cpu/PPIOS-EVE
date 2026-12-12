package com.travelbooking.model;
  import java.time.LocalDate;
   public class FlightSearchCriteria {
   private final String from,to; private final LocalDate date; private final int passengers;
public FlightSearchCriteria(String from,String to,LocalDate date,int passengers){if(from==null||!from.matches("[A-Z]{3}")||to==null||!to.matches("[A-Z]{3}")||from.equals(to)||date==null||passengers<1)throw new IllegalArgumentException("Invalid flight search");this.from=from;this.to=to;this.date=date;this.passengers=passengers;}
public boolean matches(Flight f){return f!=null&&f.routeIs(from,to)&&f.getDeparture().toLocalDate().equals(date)&&f.bookable()&&f.getAircraft().availableSeats()>=passengers;}
  public String getFrom() {
    return from;
}

public String getTo() {
    return to;
}

public LocalDate getDate() {
    return date;
}

public int getPassengers() {
    return passengers;
}
 }
