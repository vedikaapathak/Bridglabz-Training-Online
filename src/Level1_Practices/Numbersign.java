package Level1_Practices;

import java.util.Scanner;
class Numbersign{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initializing array size and integer array
        int arraySize = 5;
        int[] numbers = new int[arraySize];

        System.out.println("Enter " + arraySize + " integer numbers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            if (!sc.hasNextInt()) {
                System.err.println("Enter an integer.");
                sc.close();
                System.exit(0);
            }
            numbers[i] = sc.nextInt();
        }

        // Checking if each no. is positive, negative or zero
        System.out.println("\n--- Number Analysis ---");
        for (int i = 0; i < numbers.length; i++) {
            int currentNumber = numbers[i];
            if (currentNumber > 0) {
                if (currentNumber % 2 == 0) {
                    System.out.println(currentNumber + " is Positive and Even.");
                } else {
                    System.out.println(currentNumber + " is Positive and Odd.");
                }
            } else if (currentNumber < 0) {
                System.out.println(currentNumber + " is Negative.");
            } else {
                System.out.println(currentNumber + " is Zero.");
            }
        }

        // Comparing the first and last elements of the array
        int firstElement = numbers[0];
        int lastElement = numbers[numbers.length - 1];

        System.out.println("\n First vs Last Element Comparison");
        if (firstElement == lastElement) {
            System.out.println("First element (" + firstElement + ") is equal to last element (" + lastElement + ").");
        } else if (firstElement > lastElement) {
            System.out.println("First element (" + firstElement + ") is greater than last element (" + lastElement + ").");
        } else {
            System.out.println("First element (" + firstElement + ") is less than last element (" + lastElement + ").");
        }
        sc.close();
    }
}

