package com.travelbooking.model;
import java.math.*;import java.time.*;
public class Coupon {
 private final String code; private final CouponType type; private final BigDecimal value; private final LocalDate expiry; private int usesRemaining;
 public Coupon(String code,CouponType type,BigDecimal value,LocalDate expiry,int uses){if(code==null||code.isBlank()||value==null||value.signum()<=0||expiry==null||uses<1)throw new IllegalArgumentException("Invalid coupon");this.code=code;this.type=java.util.Objects.requireNonNull(type);this.value=value;this.expiry=expiry;usesRemaining=uses;}
 public boolean validOn(LocalDate date){return date!=null&&!date.isAfter(expiry)&&usesRemaining>0;}
 public BigDecimal discount(BigDecimal subtotal,LocalDate date){if(!validOn(date)||subtotal==null||subtotal.signum()<0)throw new IllegalStateException("Coupon invalid");BigDecimal d=type==CouponType.FIXED?value:subtotal.multiply(value).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);return d.min(subtotal);}
 public void consume(){if(usesRemaining<1)throw new IllegalStateException("Coupon exhausted");usesRemaining--;}
 public String getCode(){return code;} public int getUsesRemaining(){return usesRemaining;}
}
