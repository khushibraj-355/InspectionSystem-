package exception;

// Custom exception for invalid input values.
public class InvalidMeasurementException extends Exception {

    public InvalidMeasurementException(String message) {
        super(message);
    }
}
