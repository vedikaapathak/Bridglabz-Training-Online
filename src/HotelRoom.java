/*taking room code as S, D, U, no. of nights and the Yes/No flags for peak, weekend and breakfast
then assigning 2500, 4000, 7000 to rate based on the room tier
if peak is Yes, adding 25% before adding flat extras so the percentage applies only to the base price
adding 500 for weekend and 350 for breakfast if selected then multiply rate * nights for the total bill
*/
import java.util.Scanner;
public class HotelRoom{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char room = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();
        String peak = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();
        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        } else if (room == 'D') {
            rate = 4000;
        } else if (room == 'U') {
            rate = 7000;
        }
        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + (rate * 0.25);
        }
        if (weekend.equalsIgnoreCase("Yes")) {
            rate += 500;
        }
        if (breakfast.equalsIgnoreCase("Yes")) {
            rate += 350;
        }
        double total = rate * nights;
        System.out.printf("Nightly Rate : Rs %.2f\n", rate);
        System.out.printf("%d-Night Total: Rs %.2f\n", nights, total);
        sc.close();
    }
}
