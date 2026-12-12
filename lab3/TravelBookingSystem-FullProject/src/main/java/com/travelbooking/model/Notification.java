package com.travelbooking.model;
   import java.time.LocalDateTime;
   public class Notification {
   private final String recipient; private String message; private boolean read; private final LocalDateTime created=LocalDateTime.now();
public Notification(String recipient,String message){if(recipient==null||recipient.isBlank()||message==null||message.isBlank())throw new IllegalArgumentException("Invalid notification");this.recipient=recipient;this.message=message;}
public void markRead(){read=true;} public void updateMessage(String m){if(m==null||m.isBlank())throw new IllegalArgumentException("Message required");message=m;}
public boolean isUnread(){return !read;} public String getMessage(){return message;}
public String getRecipient() {
    return recipient;
}

public boolean isRead() {
    return read;
}

public LocalDateTime getCreated() {
    return created;
}
   }
