package Level2_Practices;

import java.util.Scanner;
class YoungestAndTallest{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] friendNames = {"Amar", "Akbar", "Anthony"};
        int friendCount = friendNames.length;
        int[] ages = new int[friendCount];
        double[] heights = new double[friendCount];

        for (int i = 0; i < friendNames.length; i++) {
            System.out.println("Enter details for " + friendNames[i] + ":");

            System.out.print("Age (in years): ");
            if (!input.hasNextInt()) {
                System.err.println("Invalid input! Age must be an integer.");
                input.close();
                System.exit(0);
            }
            int ageInput = input.nextInt();

            System.out.print("Height (in cm): ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Height must be a number.");
                input.close();
                System.exit(0);
            }
            double heightInput = input.nextDouble();

            // Validate positive age and height
            if (ageInput <= 0 || heightInput <= 0) {
                System.err.println("Error: Age and height must be positive values.");
                input.close();
                System.exit(0);
            }

            ages[i] = ageInput;
            heights[i] = heightInput;
        }

        // Initializing indices for youngest and tallest friend
        int youngestIndex = 0;
        int tallestIndex = 0;

        // Looping through arrays to find youngest and tallest
        for (int i = 1; i < friendNames.length; i++) {
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        System.out.println("\n--- Results ---");
        System.out.println("Youngest Friend: " + friendNames[youngestIndex] + " (Age: " + ages[youngestIndex] + ")");
        System.out.println("Tallest Friend: " + friendNames[tallestIndex] + " (Height: " + heights[tallestIndex] + " cm)");

        input.close();
    }
}

