/* deciding at each day whether to extend the current streak or
restart from today while tracking the highest total ever seen
reading the no. of days n and storing each days profit/loss in the profit array
for current streak starting from day 2, curr = Math.max(profit[i], curr + profit[i])
drops the previous streak whenever it makes todays value down,therefore starting a fresh
streak instead and for best streak, best = Math.max(best, curr) saves the highest running
total reached at any point and prints it at the end
*/
import java.util.Scanner;
public class UnbrokenStreak{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] profit= new int[n];
        System.out.println("Enter the profit/loss values:");
        for (int i = 0; i < n; i++) {
            profit[i] = sc.nextInt();
        }
        int curr= profit[0];
        int best= profit[0];

        for (int i = 1; i < n; i++) {
            curr= Math.max(profit[i], curr + profit[i]);
            best= Math.max(best, curr);
        }
        System.out.println("Best Unbroken Streak Total: " + best);
    }
}
