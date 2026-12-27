package Level2_Practices;

import java.util.Scanner;
class LargestDigits{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        if (!input.hasNextLong()) {
            System.err.println("Invalid input! Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        long number = input.nextLong();
        if (number <= 0) {
            System.err.println("Invalid number! Please enter a positive integer greater than 0.");
            input.close();
            System.exit(0);
        }

        // Defining array with maxDigit = 10 and index tracker
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;
        long tempNumber = number;

        // Extracting digits until number is 0 or array reaches maxDigit
        while (tempNumber != 0) {
            if (index == maxDigit) {
                break;
            }
            digits[index] = (int) (tempNumber % 10);
            tempNumber /= 10;
            index++;
        }

        // Finding largest and second largest digits in the stored array
        int largest = 0;
        int secondLargest = 0;

        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        System.out.println("\n--- Digit Analysis (Up to 10 digits) ---");
        System.out.println("Largest Digit: " + largest);
        System.out.println("Second Largest Digit: " + secondLargest);

        input.close();
    }
}

