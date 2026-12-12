package com.travelbooking.service;
import com.travelbooking.model.*;import com.travelbooking.exception.*;import java.util.*;
public class FlightSearchService {
 private final List<Flight> flights=new ArrayList<>();
 public void addFlight(Flight f){flights.add(java.util.Objects.requireNonNull(f));}
 public List<Flight> search(FlightSearchCriteria criteria){if(criteria==null)throw new IllegalArgumentException("Criteria required");return flights.stream().filter(criteria::matches).toList();}
 public Flight requireBookable(String number){return flights.stream().filter(f->f.getNumber().equalsIgnoreCase(number)).filter(Flight::bookable).findFirst().orElseThrow(FlightNotAvailableException::new);}
}
