package Level1_Practices;

import java.util.Scanner;
class OddEven{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        if (!sc.hasNextInt()) {
            System.err.println("Invalid input Enter an integer.");
            sc.close();
            System.exit(0);
        }
        int number = sc.nextInt();

        // Validating that the number is a natural number
        if (number <= 0) {
            System.err.println("Error: Please enter a natural number greater than 0.");
            sc.close();
            System.exit(0);
        }

        // Creating odd and even arrays and index trackers
        int arrayCapacity = (number / 2) + 1;
        int[] oddNumbers = new int[arrayCapacity];
        int[] evenNumbers = new int[arrayCapacity];
        int oddIndex = 0;
        int evenIndex = 0;

        // Iterating from 1 to number and categorize into odd or even arrays
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex] = i;
                evenIndex++;
            } else {
                oddNumbers[oddIndex] = i;
                oddIndex++;
            }
        }

        System.out.print("\nOdd Numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + " ");
        }

        System.out.print("\nEven Numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}

