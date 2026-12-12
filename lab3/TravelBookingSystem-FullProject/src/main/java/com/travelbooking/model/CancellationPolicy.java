package com.travelbooking.model;
    import java.time.*; import java.math.*; 
   public class CancellationPolicy {
   private final int freeCancellationHours; private final BigDecimal feePercentage;
public CancellationPolicy(int hours,BigDecimal fee){if(hours<0||fee==null||fee.signum()<0||fee.compareTo(new BigDecimal("100"))>0)throw new IllegalArgumentException("Invalid policy");freeCancellationHours=hours;feePercentage=fee;}
public boolean isFree(LocalDateTime departure,LocalDateTime now){return java.time.Duration.between(now,departure).toHours()>=freeCancellationHours;}
public BigDecimal fee(BigDecimal total){return total.multiply(feePercentage).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);}


public int getFreeCancellationHours() {
    return freeCancellationHours;
}

public BigDecimal getFeePercentage() {
    return feePercentage;
}
   }
