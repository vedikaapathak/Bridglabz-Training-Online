/* Firstly creating an integer array deposits of size n to store the users input via a standard for loop
and setting total to 0 to accumulate valid amounts. Then an for each loop iterates through every amount in deposits
using continue to skip 0 values without adding them and breaking to immediately terminate the loop if it encounters 99999 (emergency freeze)
Any other deposit is added to total and the final audited sum is printed once the loop finishes or freezes
*/
import java.util.Scanner;
public class Deposit{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of deposits: ");
        int n = sc.nextInt();

        int[] deposits = new int[n];
        System.out.println("Enter deposits:");
        for (int i = 0; i < n; i++) {
            deposits[i] = sc.nextInt();
        }
        int total = 0;
        for (int amount : deposits) {
            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            total += amount;
        }
        System.out.println("Audited Valid Total: Rs " + total);
        sc.close();
    }
}
