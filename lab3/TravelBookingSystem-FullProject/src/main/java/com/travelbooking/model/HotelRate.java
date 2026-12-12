package com.travelbooking.model;
import java.math.*;import java.time.*;
public class HotelRate {
 private final String code,currency; private BigDecimal nightlyPrice; private final LocalDate from,to;
 public HotelRate(String c,BigDecimal p,String cur,LocalDate f,LocalDate t){if(c==null||c.isBlank()||p==null||p.signum()<=0||cur==null||!cur.matches("[A-Z]{3}")||f==null||t==null||t.isBefore(f))throw new IllegalArgumentException("Invalid rate");code=c;nightlyPrice=p;currency=cur;from=f;to=t;}
 public void changePrice(BigDecimal p){if(p==null||p.signum()<=0)throw new IllegalArgumentException("Price must be positive");nightlyPrice=p;}
 public boolean applies(LocalDate d){return d!=null&&!d.isBefore(from)&&!d.isAfter(to);}
 public BigDecimal total(int nights){if(nights<1)throw new IllegalArgumentException("Nights must be positive");return nightlyPrice.multiply(BigDecimal.valueOf(nights));}
 public BigDecimal getNightlyPrice(){return nightlyPrice;} public String getCurrency(){return currency;} public String getCode(){return code;}
}
