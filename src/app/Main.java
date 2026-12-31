package app;

import java.util.Scanner;

import exception.InvalidMeasurementException;
import service.Inspector;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inspector inspector = new Inspector();

        try {
            // Read expected dimension and tolerance
            System.out.println("Enter expected dimension:");
            double expected = sc.nextDouble();

            System.out.println("Enter tolerance:");
            double tolerance = sc.nextDouble();

            inspector.validateDimensions(expected, tolerance);

            // Read number of components
            System.out.println("Enter number of components:");
            int n = sc.nextInt();

            inspector.validateCount(n);

            // Store actual measurements in an array
            double[] measurements = new double[n];

            System.out.println("Enter measurements of " + n + " components:");

            for (int i = 0; i < n; i++) {
                measurements[i] = sc.nextDouble();
            }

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

        }

        sc.close();
    }
}