/*• Taking a, b, c as input and calculating denominator once to avoid repeating 2*a
if d > 0 then computing sqrt(d) once into sqrtD then calculating both r1 and r2 using (-b ± sqrtD) / denominator
for d == 0 computing -b / denominator and print the single root
for complex root d < 0 printing Complex (No Real Roots) alongside the discriminant
*/
import java.util.Scanner;
public class Quadratic{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        double d = b*b - 4*a*c;
        double denominator = 2*a;

        if (d>0) {
            double sqrtD = Math.sqrt(d);
            double r1 = (-b + sqrtD) / denominator;
            double r2 = (-b - sqrtD) / denominator;

            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots\n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f\n", r1, r2);
        } else if (d==0) {
            double r = -b / denominator;
            if (r==0) r=0;

            System.out.printf("Discriminant: %.2f | Nature: One Repeated Root\n", d);
            System.out.printf("Root: %.2f\n", r);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)\n", d);
        }
        sc.close();
    }
}
