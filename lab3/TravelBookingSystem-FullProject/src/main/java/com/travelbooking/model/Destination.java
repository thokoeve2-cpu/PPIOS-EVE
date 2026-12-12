package com.travelbooking.model;
public class Destination {
 private final String destinationId; private String name,description; private final City city; private boolean featured;
 public Destination(String id,String name,String description,City city){if(id==null||id.isBlank())throw new IllegalArgumentException("ID required");destinationId=id;updateDetails(name,description);this.city=java.util.Objects.requireNonNull(city);}
 public void updateDetails(String n,String d){if(n==null||n.isBlank()||d==null||d.isBlank())throw new IllegalArgumentException("Details required");name=n.trim();description=d.trim();}
 public void feature(){featured=true;} public void removeFeature(){featured=false;}
 public String displayLocation(){return name+" - "+city.displayName();}
 public String getName(){return name;} public City getCity(){return city;} public boolean isFeatured(){return featured;}
public String getDestinationId() {
    return destinationId;
}

public String getDescription() {
    return description;
}
}
