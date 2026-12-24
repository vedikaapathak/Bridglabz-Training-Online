package Level2_practice;
import java.util.Scanner;
public class PoundsTokgms{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight in pounds: ");
        double weight_pounds = sc.nextDouble();

        double weight_kg = weight_pounds / 2.2;
        System.out.println("The weight of the person in pound is " + weight_pounds + " and in kg is " + weight_kg);
    }
}
