/*First we will initialize an array codes to store the inputs and a variable max_val to track
the largest number during the first input loop which will tell us the exact size needed for our tracking array.
then we will initialize a boolean array seen of size max_val + 1 (all false by default) to act as a direct-index checklist
along with a found flag set to false to track if we ever spot a duplicate then a second loop scans through codes from left
to right, for each number then it checks if seen no. is already true if so we found our first repeat
print its value and 1-based position (i + 1), set found = true, and break immediately
*/
import java.util.Scanner;
public class Duplicate{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of batch codes: ");
        int n = sc.nextInt();

        int[] codes = new int[n];
        int max_val = 0;

        System.out.println("Enter batch codes:");
        for (int i = 0; i < n; i++) {
            codes[i] = sc.nextInt();
            if (codes[i] > max_val) {
                max_val = codes[i];
            }
        }
        boolean[] seen = new boolean[max_val + 1];
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (seen[codes[i]]) {
                System.out.println("First Repeat Found: " + codes[i] + " (at Position " + (i + 1) + ")");
                found = true;
                break;
            }
            seen[codes[i]] = true;
        }
        if (!found) {
            System.out.println("No Repeat Found");
        }
        sc.close();
    }
}
