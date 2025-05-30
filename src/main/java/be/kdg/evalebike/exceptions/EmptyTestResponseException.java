package be.kdg.evalebike.exceptions;

public class EmptyTestResponseException extends RuntimeException {
    public EmptyTestResponseException(String message) {
        super(message);
    }

    public EmptyTestResponseException(String message, Throwable cause) {
        super(message, cause);
    }
}

