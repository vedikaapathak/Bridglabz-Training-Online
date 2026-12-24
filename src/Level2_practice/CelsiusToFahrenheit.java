package Level2_practice;
import java.util.Scanner;
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double result = (celsius * 9.0 / 5.0) + 32;
        System.out.println("The " + celsius + " celsius is " + result + " fahrenheit");
    }
}
