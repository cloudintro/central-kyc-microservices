package io.spring.pan.exception;

public class PanException extends RuntimeException {
    public PanException(String message) {
        super(message);
    }

    public PanException(String message, Throwable cause) {
        super(message, cause);
    }
}
