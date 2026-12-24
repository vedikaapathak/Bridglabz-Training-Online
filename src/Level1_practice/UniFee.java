package Level1_practice;
import java.util.Scanner;
public class UniFee{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter course fee: ");
        double fee = sc.nextDouble();
        System.out.print("Enter discount percentage: ");
        double discount_per= sc.nextDouble();

        double discount= (fee * discount_per) /100.0;
        double final_fee= fee-discount;
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + final_fee);
    }
}
