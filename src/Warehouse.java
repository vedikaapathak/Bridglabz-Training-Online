/* reading the number of crates n, creating an integer array weights of size n to store the inputs while collecting
their overall sum in total and setting left_sum to 0 and a tracking flag found to false. Then a single for loop iterates
through each crate index i from 0 to n - 1 calculating the sum to the right as total - left_sum - weights[i]
if left_sum equals right_sum, it prints the 1-based slot and weight, sets found = true, and exits early with break
otherwise adding weights[i] to left_sum before moving to the next crate. Then finally if the loop finishes without finding
a match, it prints "No Balance Point"
*/
import java.util.Scanner;
public class Warehouse{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of crates: ");
        int n = sc.nextInt();

        int[] weights = new int[n];
        int total = 0;

        System.out.println("Enter crate weights:");
        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
            total += weights[i];
        }
        int left_sum = 0;
        boolean found = false;

        for (int i = 0; i < n; i++) {
            int right_sum = total - left_sum - weights[i];

            if (left_sum == right_sum) {
                System.out.println("Balance Point: Slot " + (i + 1) + " (Weight: " + weights[i] + ")");
                found = true;
                break;
            }
            left_sum += weights[i];
        }
        if (!found) {
            System.out.println("No Balance Point");
        }
        sc.close();
    }
}
