package Level1_practice;
import java.util.Scanner;
public class TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base and height in cm: ");
        double base_cm = sc.nextDouble();
        double height_cm = sc.nextDouble();

        double area_cm = 0.5 * base_cm * height_cm;
        double area_in= area_cm / (2.54 * 2.54);
        System.out.println("The Area of the triangle in sq in is " + area_in + " and sq cm is " + area_cm);
    }
}

