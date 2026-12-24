package Level1_practice;
import java.util.Scanner;
public class Distance{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the distance in feet: ");
        double distance_feet = sc.nextDouble();

        double yards= distance_feet / 3.0;
        double miles= yards / 1760.0;
        System.out.println("The distance in yards is " + yards + " while the distance in miles is " + miles);
    }
}
