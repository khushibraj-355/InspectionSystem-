package app;

import java.util.InputMismatchException;
import java.util.Scanner;

import exception.InvalidMeasurementException;
import service.Inspector;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inspector inspector = new Inspector();

        try {
            // Read expected dimension and tolerance
            double expected = sc.nextDouble();
            double tolerance = sc.nextDouble();

            // Read number of components
            int n = sc.nextInt();

            inspector.validateCount(n);

            // Store actual measurements in an array
            double[] measurements = new double[n];

            for (int i = 0; i < n; i++) {
                measurements[i] = sc.nextDouble();
            }

            // Check the values after reading all the input
            inspector.validateDimensions(expected, tolerance);
            inspector.validateMeasurements(measurements);

            // Inspect each component
            int acceptedCount = 0;

            for (int i = 0; i < n; i++) {

                String status = inspector.inspectComponent(
                        expected, tolerance, measurements[i]);

                System.out.println("Component " + (i + 1) + ": " + status);

                if (status.equals("ACCEPTED")) {
                    acceptedCount++;
                }
            }

            // Calculate acceptance percentage
            double acceptanceRate = (acceptedCount * 100.0) / n;

            System.out.printf("Acceptance Rate: %.2f%%\n", acceptanceRate);

        } catch (InvalidMeasurementException e) {

            System.out.println("InvalidMeasurementException: " + e.getMessage());

        } catch (InputMismatchException e) {

            System.out.println("InvalidMeasurementException: Input must be numbers.");

        }

        sc.close();
    }
}