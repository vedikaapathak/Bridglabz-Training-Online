package Level2_practice;
import java.util.Scanner;
public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        double result = (fahrenheit - 32) * 5.0 / 9.0;
        System.out.println("The " + fahrenheit + " fahrenheit is " + result + " celsius");
    }
}
