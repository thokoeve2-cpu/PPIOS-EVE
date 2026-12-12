package com.travelbooking.model;
   import java.math.BigDecimal;
   public class PriceQuote {
   private final BigDecimal base; private BigDecimal taxes,fees;
public PriceQuote(BigDecimal base,BigDecimal taxes,BigDecimal fees){if(base==null||taxes==null||fees==null||base.signum()<0||taxes.signum()<0||fees.signum()<0)throw new IllegalArgumentException("Invalid quote");this.base=base;this.taxes=taxes;this.fees=fees;}
public BigDecimal total(){return base.add(taxes).add(fees);} public void updateTaxes(BigDecimal v){if(v==null||v.signum()<0)throw new IllegalArgumentException("Invalid tax");taxes=v;} public void updateFees(BigDecimal v){if(v==null||v.signum()<0)throw new IllegalArgumentException("Invalid fee");fees=v;}
   public BigDecimal getBase() {
    return base;
}

public BigDecimal getTaxes() {
    return taxes;
}

public BigDecimal getFees() {
    return fees;
}
}
