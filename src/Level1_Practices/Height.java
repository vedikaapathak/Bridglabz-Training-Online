package Level1_Practices;

import java.util.Scanner;
class Height{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        // Initializing number of players and array to store heights
        int teamSize = 11;
        double[] heights = new double[teamSize];
        double sumOfHeights = 0.0;

        // Getting height inputs for all players
        System.out.println("Enter the heights of " + teamSize + " football players:");
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Player " + (i + 1) + " height: ");
            if (!sc.hasNextDouble()) {
                System.err.println("Invalid input Height must be a number.");
                sc.close();
                System.exit(0);
            }

            double playerHeight = sc.nextDouble();
            if (playerHeight <= 0) {
                System.err.println("Invalid height! Height must be greater than zero.");
                sc.close();
                System.exit(0);
            }

            heights[i] = playerHeight;
        }

        for (int i = 0; i < heights.length; i++) {
            sumOfHeights += heights[i];
        }

        double meanHeight = sumOfHeights / heights.length;
        System.out.printf("\nMean height of the football team: %.2f\n", meanHeight);
        sc.close();
    }
}

