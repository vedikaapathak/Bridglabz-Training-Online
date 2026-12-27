package Level1_Practices;

import java.util.Scanner;
class Sum{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int maxCapacity = 10;
        double[] values = new double[maxCapacity];
        double total = 0.0;
        int index = 0;

        // Using while loop to accept numbers until 0, negative or capacity reached
        System.out.println("Enter positive numbers (up to " + maxCapacity + "). Enter 0 or a negative number to stop:");
        while (true) {
            // Breaking if array reaches max capacity
            if (index == values.length) {
                System.out.println("Maximum limit of " + maxCapacity + " numbers reached.");
                break;
            }

            System.out.print("Enter number " + (index + 1) + ": ");
            if (!sc.hasNextDouble()) {
                System.err.println("Enter a valid value.");
                sc.close();
                System.exit(0);
            }
            double userEntry = sc.nextDouble();

            // Breaking if user enters 0 or a negative number
            if (userEntry <= 0) {
                break;
            }

            // Storing valid positive number and increment index
            values[index] = userEntry;
            index++;
        }

        // Calculating the total
        System.out.println("\n--- Entered Numbers ---");
        for (int i = 0; i < index; i++) {
            System.out.println("Element " + (i + 1) + ": " + values[i]);
            total += values[i];
        }

        System.out.println("Total Sum: " + total);
        sc.close();
    }
}

