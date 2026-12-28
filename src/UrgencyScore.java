import java.util.Scanner;
public class UrgencyScore{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Is it Fragile: ");
        boolean isFragile = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Is it Perishable: ");
        boolean isPerishable = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Is it Express: ");
        boolean isExpress = sc.next().equalsIgnoreCase("Yes");

        System.out.print("Enter Distance: ");
        int distance = sc.nextInt();

        int score = 0;
        if (isFragile) {
            score += 40;
        }
        if (isPerishable) {
            score += 50;
        }
        if (isExpress) {
            score += 30;
        }
        if (distance > 200) {
            score += 20;
        }
        String tier;
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }
        System.out.println("Priority Score: " + score + " | Tier: " + tier);
        sc.close();
    }
}

