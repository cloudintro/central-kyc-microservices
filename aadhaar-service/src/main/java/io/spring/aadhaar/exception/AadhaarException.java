package io.spring.aadhaar.exception;

public class AadhaarException extends RuntimeException {
    public AadhaarException(String message) {
        super(message);
    }

    public AadhaarException(String message, Throwable cause) {
        super(message, cause);
    }
}
