package Level1_practice;
import java.util.Scanner;
public class Price{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter unit price: ");
        double unit_price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double total_price = unit_price * quantity;
        System.out.println("The total purchase price is INR " + total_price + " if the quantity " + quantity + " and unit price is INR " + unit_price);
    }
}
