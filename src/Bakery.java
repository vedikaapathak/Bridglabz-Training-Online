/* Reading the no. of loaves and butter buns the customer ordered
then multiply loaves by 40, multiply buns by 15 and add those two values together with the 5 rupee bag fee
then printing each item's cost, the bag fee and the final total */

import java.util.Scanner;
public class Bakery{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int loaves = sc.nextInt();
        int buns = sc.nextInt();

        double loaf_total = loaves * 40.0;
        double bun_total = buns * 15.0;
        double bag_fee = 5.0;
        double grand_total = loaf_total + bun_total + bag_fee;

        System.out.println("Bread Loaves (" + loaves + " x Rs 40.00): Rs " + String.format("%.2f", loaf_total));
        System.out.println("Butter Buns (" + buns + " x Rs 15.00) : Rs " + String.format("%.2f", bun_total));
        System.out.println("Carry Bag Fee             : Rs " + String.format("%.2f", bag_fee));
        System.out.println("Total Payable             : Rs " + String.format("%.2f", grand_total));
    }
}
