/*First we will read the user's annual income
then instead of slicing the income piece by piece, we will check the highest slab the income crosses into.
it taxes only the extra money above that slab limit at the top rate, and simply adds the fixed,
full tax from all the lower slabs that is 5% on the 3L–7L slab, and 10% on the 7L–12L slab
if the income is 3 lakh or below, the base tax stays 0
then we will calculate a 4% cess on top of it, adding them together for the total tax
and subtracting that from the original income to get the net take home pay.
then printing all the four values*/
import java.util.Scanner;
public class IncomeTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double income = sc.nextDouble();
        double base_tax = 0.0;

        if (income > 1200000) {
            base_tax += (income - 1200000) * 0.15;
            base_tax += 500000 * 0.10;
            base_tax += 400000 * 0.05;
        } else if (income > 700000) {
            base_tax += (income - 700000) * 0.10;
            base_tax += 400000 * 0.05;
        } else if (income > 300000) {
            base_tax += (income - 300000) * 0.05;
        }

        double cess = base_tax * 0.04;
        double total_tax = base_tax + cess;
        double netTakeHome = income - total_tax;
        System.out.printf("Base Tax      : Rs %.2f%n", base_tax);
        System.out.printf("Cess (4%%)     : Rs %.2f%n", cess);
        System.out.printf("Total Tax     : Rs %.2f%n", total_tax);
        System.out.printf("Net Take-Home : Rs %.2f%n", netTakeHome);

        sc.close();
    }
}

