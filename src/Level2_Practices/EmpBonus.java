package Level2_Practices;
import java.util.Scanner;

class ZaraEmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Declare constants for employee count, service threshold, and bonus rates
        int employeeCount = 10;
        double serviceThresholdYears = 5.0;
        double highBonusRate = 0.05;
        double lowBonusRate = 0.02;

        // Declare arrays to store employee data and calculations
        double[] oldSalaries = new double[employeeCount];
        double[] yearsOfService = new double[employeeCount];
        double[] bonusAmounts = new double[employeeCount];
        double[] newSalaries = new double[employeeCount];

        // Declare variables for totals
        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Loop to take and validate salary and years of service for 10 employees
        System.out.println("Enter salary and years of service for " + employeeCount + " employees:");
        for (int i = 0; i < oldSalaries.length; i++) {
            System.out.println("\nEmployee " + (i + 1) + ":");
            System.out.print("Enter Salary: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double salaryInput = input.nextDouble();

            System.out.print("Enter Years of Service: ");
            if (!input.hasNextDouble()) {
                System.err.println("Invalid input! Please enter a numeric value.");
                input.next();
                i--;
                continue;
            }
            double serviceInput = input.nextDouble();

            // Validate that salary is positive and service years are non-negative
            if (salaryInput <= 0 || serviceInput < 0) {
                System.err.println("Invalid values! Salary must be > 0 and service >= 0. Enter again.");
                i--;
                continue;
            }

            // Store valid inputs
            oldSalaries[i] = salaryInput;
            yearsOfService[i] = serviceInput;
        }

        // Calculate bonus, new salary, and cumulative totals
        for (int i = 0; i < oldSalaries.length; i++) {
            double applicableRate = (yearsOfService[i] > serviceThresholdYears) ? highBonusRate : lowBonusRate;
            bonusAmounts[i] = oldSalaries[i] * applicableRate;
            newSalaries[i] = oldSalaries[i] + bonusAmounts[i];

            totalBonus += bonusAmounts[i];
            totalOldSalary += oldSalaries[i];
            totalNewSalary += newSalaries[i];
        }

        // Display total bonus payout, total old salary, and total new salary
        System.out.println("\n--- Zara Company Payroll Summary ---");
        System.out.printf("Total Old Salary: %.2f\n", totalOldSalary);
        System.out.printf("Total Bonus Payout: %.2f\n", totalBonus);
        System.out.printf("Total New Salary: %.2f\n", totalNewSalary);

        // Close the Scanner object
        input.close();
    }
}
