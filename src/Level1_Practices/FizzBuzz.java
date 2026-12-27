package Level1_Practices;
import java.util.Scanner;
class FizzBuzz{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input Enter an integer.");
            input.close();
            System.exit(0);
        }
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid Number! Please enter a positive integer greater than 0.");
            input.close();
            System.exit(0);
        }

        // Define FizzBuzz divisors and array size (0 to number inclusive)
        int fizzDivisor = 3;
        int buzzDivisor = 5;
        int arrayLength = number + 1;
        String[] fizzBuzzResults = new String[arrayLength];

        // Loop from 0 to number and populate the String array
        for (int i = 0; i < fizzBuzzResults.length; i++) {
            if (i == 0) {
                fizzBuzzResults[i] = String.valueOf(i);
            } else if (i % fizzDivisor == 0 && i % buzzDivisor == 0) {
                fizzBuzzResults[i] = "FizzBuzz";
            } else if (i % fizzDivisor == 0) {
                fizzBuzzResults[i] = "Fizz";
            } else if (i % buzzDivisor == 0) {
                fizzBuzzResults[i] = "Buzz";
            } else {
                fizzBuzzResults[i] = String.valueOf(i);
            }
        }

        // Display results for each index position
        System.out.println("\n--- FizzBuzz Results ---");
        for (int i = 0; i < fizzBuzzResults.length; i++) {
            System.out.println("Position " + i + " = " + fizzBuzzResults[i]);
        }

        // Close the Scanner object
        input.close();
    }
}
