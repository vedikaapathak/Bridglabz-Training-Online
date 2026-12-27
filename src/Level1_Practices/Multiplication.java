package Level1_Practices;

import java.util.Scanner;
class Multiplication{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number for multiplication table: ");
        if (!sc.hasNextInt()) {
            System.err.println("Enter an integer.");
            sc.close();
            System.exit(0);
        }
        int number = sc.nextInt();

        // Defining array to store multiplication results
        int tableLimit = 10;
        int[] multiplicationTable = new int[tableLimit];

        // Calculating multiplication values from 1 to 10
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = i + 1;
            multiplicationTable[i] = number * multiplier;
        }

        System.out.println("\n--- Multiplication Table of " + number + " ---");
        for (int i = 0; i < multiplicationTable.length; i++) {
            int multiplier = i + 1;
            System.out.println(number + " * " + multiplier + " = " + multiplicationTable[i]);
        }
        sc.close();
    }
}
