package Level1_practice;
import java.util.Scanner;
public class Height{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your height in cm: ");
        double height_cm= sc.nextDouble();

        double total_in= height_cm /2.54;
        int feet= (int) (total_in /12);
        double inches= total_in %12;
        System.out.println("Your Height in cm is " + height_cm + " while in feet is " + feet + " and inches is " + inches);
    }
}
