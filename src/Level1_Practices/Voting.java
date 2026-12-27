package Level1_Practices;

import java.util.Scanner;
class Voting{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int totalStudents = 10;
        int votingAge = 18;
        int[] studentAges = new int[totalStudents];

        // Taking input for the age of each student
        System.out.println("Enter the ages of " + totalStudents + " students:");
        for (int i = 0; i < studentAges.length; i++) {
            System.out.print("Student " + (i + 1) + " age: ");
            if (!sc.hasNextInt()) {
                System.err.println("Enter a valid integer.");
                sc.close();
                System.exit(0);
            }
            studentAges[i] = sc.nextInt();
        }

        // Looping through the array and checking voting eligibility
        System.out.println("\nVoting Eligibility Results ");
        for (int i = 0; i < studentAges.length; i++) {
            int currentAge = studentAges[i];
            if (currentAge < 0) {
                System.out.println("Invalid age: " + currentAge);
            } else if (currentAge >= votingAge) {
                System.out.println("The student with the age " + currentAge + " can vote.");
            } else {
                System.out.println("The student with the age " + currentAge + " cannot vote.");
            }
        }
        sc.close();
    }
}

