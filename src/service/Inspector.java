package service;

import exception.InvalidMeasurementException;
import model.InspectionStatus;

public class Inspector {

    // Check the expected dimension and tolerance.
    public void validateDimensions(double expected, double tolerance)
            throws InvalidMeasurementException {

        if (expected <= 0) {
            throw new InvalidMeasurementException(
                    "Expected dimension must be positive.");
        }

        if (tolerance < 0) {
            throw new InvalidMeasurementException(
                    "Tolerance cannot be negative.");
        }

        if (tolerance >= expected) {
            throw new InvalidMeasurementException(
                    "Tolerance must be smaller than the expected dimension.");
        }
    }

    // Check whether the number of components is valid.
    public void validateCount(int n) throws InvalidMeasurementException {
        if (n < 1 || n > 100) {
            throw new InvalidMeasurementException(
                    "Number of components must be between 1 and 100.");
        }
    }

    // Check that every actual measurement is positive.
    public void validateMeasurements(double[] measurements)
            throws InvalidMeasurementException {

        for (int i = 0; i < measurements.length; i++) {
            if (measurements[i] <= 0) {
                throw new InvalidMeasurementException(
                        "Measurement must be positive.");
            }
        }
    }

    // Classify one component using the inclusive tolerance range.
    public String inspectComponent(double expected, double tolerance, double actual) {

        // 0.000001 covers small rounding errors in decimal numbers
        double minimum = expected - tolerance - 0.000001;
        double maximum = expected + tolerance + 0.000001;

        if (actual >= minimum && actual <= maximum) {
            return InspectionStatus.ACCEPTED;
        } else {
            return InspectionStatus.REJECTED;
        }
    }
}
