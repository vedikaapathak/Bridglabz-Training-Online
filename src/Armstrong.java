/*To check if no. is an armstrong no. we will first find its total digit count
so the code works dynamically for any number length.
then using a while loop it will extract each digit from right to left with modulo 10
and raise it to the power of the total digits, add it to sum and remove the last digit using / 10
and then if the total sum equals the original no. print Special Match otherwise Regular
*/
import java.util.Scanner;
public class Armstrong{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] test_numbers = new int[n];
        for (int i = 0; i < n; i++) {
            test_numbers[i] = sc.nextInt();
        }
        for (int num : test_numbers) {
            int digits = String.valueOf(num).length();
            int temp = num;
            int sum = 0;
            while (temp > 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, digits);
                temp /= 10;
            }
            if (sum == num) {
                System.out.println(num + " -> Special Match");
            } else {
                System.out.println(num + " -> Regular");
            }
        }
        sc.close();
    }
}
