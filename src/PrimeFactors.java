/*finding prime factors using trial division up to square root of n. firstly creating a dynamic ArrayList
called factors to store the results. creating an outer for loop to iterate
potential divisors d starting from 2 up to square root of n (d * d <= n),
while an inner loop repeatedly divides n by d (n /= d) and records d as long as it divides evenly (n % d == 0),
which completely strips out all multiples of d so composite divisors are automatically skipped.
then if n is still greater than 1 after the loops end, that remaining value is a single large prime factor and
is added to the list before printing the result
*/
import java.util.*;
public class PrimeFactors{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        List<Integer> factors = new ArrayList<>();

        for (int d = 2; d * d <= n; d++) {
            while (n % d == 0) {
                factors.add(d);
                n /= d;
            }
        }
        if (n > 1) {
            factors.add(n);
        }
        System.out.println("Prime Factors of " + original + ": " + factors);
        sc.close();
    }
}
