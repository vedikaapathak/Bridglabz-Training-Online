package Level1_Practices;

import java.util.Scanner;
class Factors{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        if (!sc.hasNextInt()) {
            System.err.println("Invalid input Enter an integer.");
            sc.close();
            System.exit(0);
        }
        int number = sc.nextInt();

        if (number <= 0) {
            System.err.println("Invalid Number enter a positive integer");
            sc.close();
            System.exit(0);
        }
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Looping from 1 to number to find factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                // Resizing array if current index reaches maxFactor
                if (index == maxFactor) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];

                    // Copy existing elements into the larger temp array
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }

                factors[index] = i;
                index++;
            }
        }
        System.out.print("\nFactors of " + number + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}
