import java.util.Scanner;
public class ChangeOwned{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Paid: ");
        int paid = sc.nextInt();

        System.out.print("Ticket Fare: ");
        int fare = sc.nextInt();
        if (paid < fare) {
            System.out.println("Insufficient payment.");
            sc.close();
            return;
        }
        int change = paid - fare;
        System.out.println("Change Owed: Rs " + change);

        if (change == 0) {
            System.out.println("No change needed.");
            sc.close();
            return;
        }

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        boolean isFirst = true;

        for (int note : denominations) {
            int count = change / note;

            if (count > 0) {
                if (!isFirst) {
                    System.out.print(" | ");
                }
                System.out.print(note + "x" + count);
                isFirst = false;

                change %= note;
            }
        }
        System.out.println();
        sc.close();
    }
}

