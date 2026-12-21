/*taking the inputs and if the credit score is under 600 reject them
 if the score is 750 or above and debt is 40% or below, approve them for the Prime rate
 and if the score is between 600 and 749, debt is 35% or below and income is at least 400000 approve them for the Standard rate
 if none matches, send the application to manual review
*/
import java.util.Scanner;
public class LoanApproval {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // used to ignore any text, space, or symbol that is not a digit, to easily compare values
        sc.useDelimiter("[^0-9]+");

        int score = sc.nextInt();
        long income = sc.nextLong();
        int debt = sc.nextInt();
        String decision;

        if (score < 600) {
            decision = "Rejected";
        } else if (score >= 750 && debt <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
        sc.close();
    }
}
