package be.kdg.evalebike.exceptions;

public class TestBenchCommunicationException extends RuntimeException {
    public TestBenchCommunicationException(String message, Throwable cause) {
        super(message, cause);
    }

    public TestBenchCommunicationException(String message) {
        super(message);
    }
}

