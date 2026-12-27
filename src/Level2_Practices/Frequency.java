package Level2_Practices;

import java.util.Scanner;
class Frequency{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        if (!sc.hasNextLong()) {
            System.err.println("Invalid input! Please enter a valid integer.");
            sc.close();
            System.exit(0);
        }
        long number = sc.nextLong();

        if (number < 0) {
            System.err.println("Enter a non negative integer.");
            sc.close();
            System.exit(0);
        }

        // Finding the count of digits in the number
        int digitCount = (number == 0) ? 1 : 0;
        long tempNumber = number;
        while (tempNumber > 0) {
            digitCount++;
            tempNumber /= 10;
        }

        // Saving each digit of the number into an array
        int[] digits = new int[digitCount];
        tempNumber = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (tempNumber % 10);
            tempNumber /= 10;
        }

        // Defining frequency array of size 10
        int totalPossibleDigits = 10;
        int[] frequency = new int[totalPossibleDigits];

        for (int i = 0; i < digits.length; i++) {
            int currentDigit = digits[i];
            frequency[currentDigit]++;
        }

        System.out.println("\nDigit Frequency in " + number);
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " occurs " + frequency[i] + " time(s).");
            }
        }
        sc.close();
    }
}
