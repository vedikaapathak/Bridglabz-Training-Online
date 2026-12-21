/* Taking total eggs collected as input
 Then dividing totalEggs by 12 to get the whole number of full trays
Then we will find the remainder that is totalEggs % 12 to get the loose leftover eggs.
Then printing all three values */

import java.util.Scanner;

public class Eggcarton{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total Eggs Collected: ");
        int totalEggs = sc.nextInt();

        int fullTrays = totalEggs / 12;
        int leftoverEggs = totalEggs % 12;

        System.out.println("Total Eggs    : " + totalEggs);
        System.out.println("Full Trays(12): " + fullTrays);
        System.out.println("Leftover Eggs : " + leftoverEggs);

        sc.close();
    }
}
