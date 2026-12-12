package com.travelbooking.model;
import java.math.BigDecimal;
   public class BookingItem {
   private final String description; private final BigDecimal price; private final int quantity;
public BookingItem(String description,BigDecimal price,int quantity){if(description==null||description.isBlank()||price==null||price.signum()<0||quantity<1)throw new IllegalArgumentException("Invalid booking item");this.description=description;this.price=price;this.quantity=quantity;}
public BigDecimal subtotal(){return price.multiply(BigDecimal.valueOf(quantity));} public boolean isComplimentary(){return price.signum()==0;}
  public String getDescription() {
    return description;
}

public BigDecimal getPrice() {
    return price;
}

public int getQuantity() {
    return quantity;
}
 }
