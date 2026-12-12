package com.travelbooking.exception;
public class DocumentExpiredException extends RuntimeException {
    public DocumentExpiredException(String message) { super(message == null || message.isBlank() ? "Travel document has expired" : message); }
    public DocumentExpiredException() { this("Travel document has expired"); }
}
