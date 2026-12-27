package Level2_Practices;

import java.util.Scanner;
class Reverse{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer to reverse: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input! Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid number! Please enter a positive integer greater than 0.");
            input.close();
            System.exit(0);
        }

        // Counting the number of digits
        int digitCount = 0;
        int tempNumber = number;
        while (tempNumber > 0) {
            digitCount++;
            tempNumber /= 10;
        }

        // Storing original digits in left-to-right order
        int[] digits = new int[digitCount];
        tempNumber = number;
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = tempNumber % 10;
            tempNumber /= 10;
        }

        // Creating reversed array and copy elements in reverse order
        int[] reversedDigits = new int[digitCount];
        for (int i = 0; i < digits.length; i++) {
            reversedDigits[i] = digits[digits.length - 1 - i];
        }
        System.out.print("\nReversed Number Digits: ");
        for (int i = 0; i < reversedDigits.length; i++) {
            System.out.print(reversedDigits[i]);
        }
        System.out.println();

        input.close();
    }
}
