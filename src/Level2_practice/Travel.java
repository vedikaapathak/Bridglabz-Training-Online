package Level2_practice;
import java.util.Scanner;
public class Travel{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name of traveler: ");
        String name = sc.nextLine();

        System.out.print("Enter the starting city: ");
        String fromCity = sc.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = sc.nextLine();

        System.out.print("Enter the destination city: ");
        String toCity = sc.nextLine();

        System.out.print("Enter distance from " + fromCity + " to " + viaCity + " in miles: ");
        double fromToVia = sc.nextDouble();

        System.out.print("Enter distance from " + viaCity + " to " + toCity + " in miles: ");
        double viaToFinalCity = sc.nextDouble();

        System.out.print("Enter time taken from " + fromCity + " to " + viaCity + " in mins: ");
        int timeFromToVia = sc.nextInt();

        System.out.print("Enter time taken from " + viaCity + " to " + toCity + " in mins: ");
        int timeViaToFinalCity = sc.nextInt();

        double total_distance = fromToVia + viaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name + " from " + fromCity + " to " + toCity +
                " via " + viaCity + " is " + total_distance + " miles and the Total Time taken is " + totalTime + " minutes");
    }
}
