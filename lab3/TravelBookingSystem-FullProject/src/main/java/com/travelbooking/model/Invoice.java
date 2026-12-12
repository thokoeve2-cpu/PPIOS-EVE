package com.travelbooking.model;
import java.math.*;import java.time.*;
public class Invoice {
 private final String invoiceNumber; private final String bookingReference; private final BigDecimal total; private final LocalDate issueDate; private LocalDate dueDate; private boolean settled;
 public Invoice(String number,String booking,BigDecimal total,LocalDate due){if(number==null||number.isBlank()||booking==null||booking.isBlank()||total==null||total.signum()<0||due==null)throw new IllegalArgumentException("Invalid invoice");invoiceNumber=number;bookingReference=booking;this.total=total;issueDate=LocalDate.now();dueDate=due;}
 public void extendDueDate(LocalDate date){if(settled||date==null||date.isBefore(dueDate))throw new IllegalArgumentException("Due date can only be extended");dueDate=date;}
 public void settle(){if(settled)throw new IllegalStateException("Already settled");settled=true;}
 public boolean overdue(LocalDate today){return !settled&&today!=null&&today.isAfter(dueDate);}
 public BigDecimal getTotal(){return total;} public String getInvoiceNumber(){return invoiceNumber;}
 public String getBookingReference() {
    return bookingReference;
}

public LocalDate getIssueDate() {
    return issueDate;
}

public LocalDate getDueDate() {
    return dueDate;
}

public boolean isSettled() {
    return settled;
}
}
