package Level1_Practices;

import java.util.Scanner;
class MultiplicationSixToNine {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter an number: ");
        if (!sc.hasNextInt()) {
            System.err.println("Enter a valid integer.");
            sc.close();
            System.exit(0);
        }
        int number = sc.nextInt();

        int startMultiplier = 6;
        int endMultiplier = 9;
        int rangeSize = (endMultiplier - startMultiplier) + 1;
        int[] multiplicationResult = new int[rangeSize];

        // Computing multiplication from 6 to 9
        for (int i = 0; i < multiplicationResult.length; i++) {
            int currentMultiplier = startMultiplier + i;
            multiplicationResult[i] = number * currentMultiplier;
        }

        System.out.println("\n Multiplication Table of " + number + " (6 to 9) ");
        for (int i = 0; i < multiplicationResult.length; i++) {
            int currentMultiplier = startMultiplier + i;
            System.out.println(number + " * " + currentMultiplier + " = " + multiplicationResult[i]);
        }
        sc.close();
    }
}
