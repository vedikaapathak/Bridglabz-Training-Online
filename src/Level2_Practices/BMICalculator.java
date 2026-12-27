package Level2_Practices;

import java.util.Scanner;
class BMICalculator{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of persons: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input! Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int personCount = input.nextInt();
        if (personCount <= 0) {
            System.err.println("Error: Number of persons must be greater than 0.");
            input.close();
            System.exit(0);
        }

        // Declaring BMI threshold variables from the table and conversion constant
        double cmToMetersDivisor = 100.0;
        double underweightMax = 18.4;
        double normalMax = 24.9;
        double overweightMax = 39.9;

        // Declaring 1D arrays for weight, height, BMI, and weight status
        double[] weights = new double[personCount];
        double[] heightsCm = new double[personCount];
        double[] bmiValues = new double[personCount];
        String[] weightStatuses = new String[personCount];

        for (int i = 0; i < personCount; i++) {
            System.out.println("\nPerson " + (i + 1) + ":");
            System.out.print("Enter Weight (in kg): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Weight must be numeric.");
                input.close();
                System.exit(0);
            }
            double weightInput = input.nextDouble();

            System.out.print("Enter Height (in cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Height must be numeric.");
                input.close();
                System.exit(0);
            }
            double heightInput = input.nextDouble();

            if (weightInput <= 0 || heightInput <= 0) {
                System.err.println("Error: Weight and height must be positive values.");
                input.close();
                System.exit(0);
            }

            weights[i] = weightInput;
            heightsCm[i] = heightInput;
        }

        // Calculating BMI and determine weight status using the exact table limits
        for (int i = 0; i < bmiValues.length; i++) {
            double heightInMeters = heightsCm[i] / cmToMetersDivisor;
            bmiValues[i] = weights[i] / (heightInMeters * heightInMeters);

            if (bmiValues[i] <= underweightMax) {
                weightStatuses[i] = "Underweight";
            } else if (bmiValues[i] <= normalMax) {
                weightStatuses[i] = "Normal";
            } else if (bmiValues[i] <= overweightMax) {
                weightStatuses[i] = "Overweight";
            } else {
                weightStatuses[i] = "Obese";
            }
        }

        System.out.println("\n--- Team BMI Report ---");
        for (int i = 0; i < personCount; i++) {
            System.out.printf("Person %d | Height: %.1f cm | Weight: %.1f kg | BMI: %.2f | Status: %s\n",
                    (i + 1), heightsCm[i], weights[i], bmiValues[i], weightStatuses[i]);
        }
        input.close();
    }
}

