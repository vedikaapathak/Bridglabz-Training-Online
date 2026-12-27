package Level1_Practices;

import java.util.Scanner;

class OneDArray{
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Take user input for rows and validate
        System.out.print("Enter the number of rows: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input! Rows must be an integer.");
            input.close();
            System.exit(0);
        }
        int rows = input.nextInt();

        // Take user input for columns and validate
        System.out.print("Enter the number of columns: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input! Columns must be an integer.");
            input.close();
            System.exit(0);
        }
        int columns = input.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.err.println("Invalid dimensions! Rows and columns must be positive integers.");
            input.close();
            System.exit(0);
        }

        // Create 2D array (matrix) and populate with user input
        int[][] matrix = new int[rows][columns];
        System.out.println("Enter the elements of the " + rows + "x" + columns + " matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                if (!input.hasNextInt()) {
                    System.err.println("Invalid input! Matrix elements must be integers.");
                    input.close();
                    System.exit(0);
                }
                matrix[i][j] = input.nextInt();
            }
        }

        // Create 1D array of size rows * columns
        int totalElements = rows * columns;
        int[] oneDArray = new int[totalElements];
        int index = 0;

        // Copy elements from 2D matrix into 1D array
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                oneDArray[index] = matrix[i][j];
                index++;
            }
        }

        // Display the copied 1D array
        System.out.print("\nCopied 1D Array: ");
        for (int i = 0; i < oneDArray.length; i++) {
            System.out.print(oneDArray[i] + " ");
        }
        System.out.println();

        // Close the Scanner object
        input.close();
    }
}
