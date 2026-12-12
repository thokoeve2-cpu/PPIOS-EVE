package com.travelbooking.model;
import java.time.*;import java.util.*;
public class Itinerary {
 private final String id; private final List<String> activities=new ArrayList<>(); private LocalDate startDate,endDate;
 public Itinerary(String id,LocalDate start,LocalDate end){if(id==null||id.isBlank())throw new IllegalArgumentException("ID required");this.id=id;setDates(start,end);}
 public void setDates(LocalDate s,LocalDate e){if(s==null||e==null||e.isBefore(s))throw new IllegalArgumentException("Invalid itinerary dates");startDate=s;endDate=e;}
 public void addActivity(String a){if(a==null||a.isBlank())throw new IllegalArgumentException("Activity required");activities.add(a.trim());}
 public boolean removeActivity(String a){return activities.remove(a);}
 public int durationDays(){return (int)java.time.temporal.ChronoUnit.DAYS.between(startDate,endDate)+1;}
 public List<String> getActivities(){return Collections.unmodifiableList(activities);}
 public String getId() {
    return id;
}

public LocalDate getStartDate() {
    return startDate;
}

public LocalDate getEndDate() {
    return endDate;
}
}
