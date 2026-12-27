package Level2_Practices;

import java.util.Scanner;
class StudentGrades{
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

        // Defining grading thresholds and subject count from the guidelines table
        double subjectCount = 3.0;
        double maxMarksPerSubject = 100.0;
        double gradeAThreshold = 80.0;
        double gradeBThreshold = 70.0;
        double gradeCThreshold = 60.0;
        double gradeDThreshold = 50.0;
        double gradeEThreshold = 40.0;

        // Creating 1D arrays to store marks, percentages, grades, and remarks
        double[] physicsMarks = new double[studentCount];
        double[] chemistryMarks = new double[studentCount];
        double[] mathsMarks = new double[studentCount];
        double[] percentages = new double[studentCount];
        char[] grades = new char[studentCount];
        String[] remarks = new String[studentCount];

        for (int i = 0; i < studentCount; i++) {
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

            // Validating nonnegative marks within valid range
            if (physics < 0 || chemistry < 0 || maths < 0 ||
                    physics > maxMarksPerSubject || chemistry > maxMarksPerSubject || maths > maxMarksPerSubject) {
                System.err.println("Invalid marks! Please enter positive values between 0 and 100.");
                i--;
                continue;
            }

            physicsMarks[i] = physics;
            chemistryMarks[i] = chemistry;
            mathsMarks[i] = maths;
        }

        // Calculating percentage, grade, and remark for each student
        for (int i = 0; i < percentages.length; i++) {
            double totalObtained = physicsMarks[i] + chemistryMarks[i] + mathsMarks[i];
            percentages[i] = (totalObtained / (subjectCount * maxMarksPerSubject)) * 100.0;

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

        System.out.println("\n--- Student Grade Report ---");
        for (int i = 0; i < studentCount; i++) {
            System.out.printf("Student %d | Physics: %.1f | Chemistry: %.1f | Maths: %.1f | Percentage: %.2f%% | Grade: %c (%s)\n",
                    (i + 1), physicsMarks[i], chemistryMarks[i], mathsMarks[i], percentages[i], grades[i], remarks[i]);
        }
        input.close();
    }
}

