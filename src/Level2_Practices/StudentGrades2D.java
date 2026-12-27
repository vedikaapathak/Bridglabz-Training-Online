package Level2_Practices;

import java.util.Scanner;
class StudentGrades2D{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        if (!input.hasNextInt()) {
            System.err.println("Invalid input! Please enter a valid integer.");
            input.close();
            System.exit(0);
        }
        int studentCount = input.nextInt();

        if (studentCount <= 0) {
            System.err.println("Error: Number of students must be greater than 0.");
            input.close();
            System.exit(0);
        }

        // Defining column indices, subject count and grading thresholds from the guidelines table
        int physicsCol = 0;
        int chemistryCol = 1;
        int mathsCol = 2;
        int totalSubjects = 3;
        double maxMarksPerSubject = 100.0;
        double gradeAThreshold = 80.0;
        double gradeBThreshold = 70.0;
        double gradeCThreshold = 60.0;
        double gradeDThreshold = 50.0;
        double gradeEThreshold = 40.0;

        // Creating 2D array for marks and 1D arrays for percentages, grades, and remarks
        double[][] studentMarks = new double[studentCount][totalSubjects];
        double[] percentages = new double[studentCount];
        char[] grades = new char[studentCount];
        String[] remarks = new String[studentCount];

        for (int i = 0; i < studentMarks.length; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1) + " (0 - 100):");

            System.out.print("Physics: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Marks must be numeric.");
                input.next();
                i--;
                continue;
            }
            double physics = input.nextDouble();

            System.out.print("Chemistry: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Marks must be numeric.");
                input.next();
                i--;
                continue;
            }
            double chemistry = input.nextDouble();

            System.out.print("Maths: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Marks must be numeric.");
                input.next();
                i--;
                continue;
            }
            double maths = input.nextDouble();

            // Validating positive marks within valid range
            if (physics < 0 || chemistry < 0 || maths < 0 ||
                    physics > maxMarksPerSubject || chemistry > maxMarksPerSubject || maths > maxMarksPerSubject) {
                System.err.println("Invalid marks! Please enter positive values between 0 and 100.");
                i--;
                continue;
            }

            studentMarks[i][physicsCol] = physics;
            studentMarks[i][chemistryCol] = chemistry;
            studentMarks[i][mathsCol] = maths;
        }

        // Calculate percentage, grade, and remark using the 2D array
        for (int i = 0; i < studentMarks.length; i++) {
            double totalObtained = 0.0;
            for (int j = 0; j < studentMarks[i].length; j++) {
                totalObtained += studentMarks[i][j];
            }

            percentages[i] = (totalObtained / (totalSubjects * maxMarksPerSubject)) * 100.0;

            if (percentages[i] >= gradeAThreshold) {
                grades[i] = 'A';
                remarks[i] = "Level 4, above agency-normalized standards";
            } else if (percentages[i] >= gradeBThreshold) {
                grades[i] = 'B';
                remarks[i] = "Level 3, at agency-normalized standards";
            } else if (percentages[i] >= gradeCThreshold) {
                grades[i] = 'C';
                remarks[i] = "Level 2, below, but approaching agency-normalized standards";
            } else if (percentages[i] >= gradeDThreshold) {
                grades[i] = 'D';
                remarks[i] = "Level 1, well below agency-normalized standards";
            } else if (percentages[i] >= gradeEThreshold) {
                grades[i] = 'E';
                remarks[i] = "Level 1-, too below agency-normalized standards";
            } else {
                grades[i] = 'R';
                remarks[i] = "Remedial standards";
            }
        }
        System.out.println("\n--- Student Grade Report (2D Array) ---");
        for (int i = 0; i < studentMarks.length; i++) {
            System.out.printf("Student %d | Physics: %.1f | Chemistry: %.1f | Maths: %.1f | Percentage: %.2f%% | Grade: %c (%s)\n",
                    (i + 1), studentMarks[i][physicsCol], studentMarks[i][chemistryCol], studentMarks[i][mathsCol],
                    percentages[i], grades[i], remarks[i]);
        }
        input.close();
    }
}
