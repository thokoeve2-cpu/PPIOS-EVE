package com.travelbooking.model;
   import java.time.LocalDate;
import java.math.BigDecimal;
   public class TravelInsurance {
   private final String policyNumber; private final BigDecimal premium; private final LocalDate start,end; private boolean active=true;
public TravelInsurance(String p,BigDecimal premium,LocalDate start,LocalDate end){if(p==null||p.isBlank()||premium==null||premium.signum()<=0||start==null||end==null||end.isBefore(start))throw new IllegalArgumentException("Invalid policy");policyNumber=p;this.premium=premium;this.start=start;this.end=end;}
public void cancel(){active=false;} public boolean covers(LocalDate d){return active&&d!=null&&!d.isBefore(start)&&!d.isAfter(end);} public BigDecimal getPremium(){return premium;}
   public String getPolicyNumber() {
    return policyNumber;
}

public LocalDate getStart() {
    return start;
}

public LocalDate getEnd() {
    return end;
}

public boolean isActive() {
    return active;
}
}
