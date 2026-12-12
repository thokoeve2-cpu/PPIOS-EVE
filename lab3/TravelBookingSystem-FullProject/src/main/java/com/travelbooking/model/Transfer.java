package com.travelbooking.model;
   import java.time.LocalDateTime;
import java.math.BigDecimal;
   public class Transfer {
   private final String transferId; private final String pickup,dropoff; private final LocalDateTime pickupTime; private BigDecimal fare; private boolean assigned;
public Transfer(String id,String pickup,String dropoff,LocalDateTime time,BigDecimal fare){if(id==null||id.isBlank()||pickup==null||pickup.isBlank()||dropoff==null||dropoff.isBlank()||time==null||fare==null||fare.signum()<=0)throw new IllegalArgumentException("Invalid transfer");transferId=id;this.pickup=pickup;this.dropoff=dropoff;pickupTime=time;this.fare=fare;}
public void assignDriver(){if(assigned)throw new IllegalStateException("Driver already assigned");assigned=true;} public void changeFare(BigDecimal f){if(f==null||f.signum()<=0)throw new IllegalArgumentException("Fare positive");fare=f;} public boolean isAssigned(){return assigned;}
  public String getTransferId() {
    return transferId;
}

public String getPickup() {
    return pickup;
}

public String getDropoff() {
    return dropoff;
}

public LocalDateTime getPickupTime() {
    return pickupTime;
}

public BigDecimal getFare() {
    return fare;
}
 }
