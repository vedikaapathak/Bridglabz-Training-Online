/*To find and count all prime numbers within the given range we will iterate through each number from start to end
and test for prime i * i <= num then check if square root saves unnecessary work
and if it finds any divisor it will immediately break out of the loop to move to the next no.
if no divisors are found it will print the number and increment the count
*/
public class PrimeNumber{
    public static void main(String[] args) {
        int start = 10;
        int end = 30;
        int count = 0;

        System.out.print("Primes (" + start + "-" + end + "): [");
        for (int num = start; num <= end; num++) {
            if (num <= 1) {
                continue;
            }
            boolean isPrime = true;
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                if (count > 0) {
                    System.out.print(", ");
                }
                System.out.print(num);
                count++;
            }
        }
        System.out.println("] | Count: " + count);
    }
}
