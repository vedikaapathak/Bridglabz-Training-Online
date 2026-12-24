package Level2_practice;
import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double p= sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        double r= sc.nextDouble();

        System.out.print("Enter Time: ");
        double t= sc.nextDouble();

        double simpleInterest = (p*r*t) / 100.0;
        System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + p +
                ", Rate of Interest " + r + " and Time " + t);
    }
}
