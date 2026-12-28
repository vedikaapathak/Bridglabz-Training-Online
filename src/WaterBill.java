import java.util.Scanner;
public class WaterBill{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Usage (kL): ");
        double usage = sc.nextDouble();

        double usage_charge = 0.0;

        if (usage <= 20) {
            usage_charge = usage * 15;
        } else if (usage <= 50) {
            usage_charge = (20 * 15) + ((usage - 20) * 28);
        } else {
            usage_charge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }
        if (usage < 15) {
            double rebate = 100.0;
            double total = Math.max(0.0, usage_charge - rebate); // Prevents negative bill
            System.out.printf("Usage Charge: Rs %.2f | Rebate: Rs %.2f | Total: Rs %.2f%n",
                    usage_charge, rebate, total);

        } else if (usage > 60) {
            double levy = usage_charge * 0.12;
            double total = usage_charge + levy;
            System.out.printf("Usage Charge: Rs %.2f | Levy (12%%): Rs %.2f | Total: Rs %.2f%n",
                    usage_charge, levy, total);

        } else {
            System.out.printf("Usage Charge: Rs %.2f | Total: Rs %.2f%n",
                    usage_charge, usage_charge);
        }
        sc.close();
    }
}
