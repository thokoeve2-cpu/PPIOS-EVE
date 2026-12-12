package com.travelbooking.service;
import com.travelbooking.model.*;import com.travelbooking.exception.*;import java.util.*;
public class PaymentService {
 private final Map<String,Payment> payments=new HashMap<>();
 public void register(Payment p){if(p==null||payments.putIfAbsent(p.getPaymentId(),p)!=null)throw new IllegalArgumentException("Payment invalid or duplicate");}
 public void charge(String id,boolean approved){Payment p=get(id);if(!approved){p.markFailed();throw new PaymentFailedException();}p.markPaid();}
 public void refund(String id){Payment p=get(id);if(!p.refundable())throw new RefundNotAllowedException();p.refund();}
 public Payment get(String id){Payment p=payments.get(id);if(p==null)throw new PaymentFailedException("Payment not found");return p;}
}
