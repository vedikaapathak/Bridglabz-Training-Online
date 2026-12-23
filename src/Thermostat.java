/* converting the first character of the season input to uppercase so both s and S or w and W match reliably
if the season letter is invalid it will jump to default printing invalid season
in switch case testing the extreme temperature first > 28 for summer, < 16 for winter
then the middle eco band >= 23 or <= 22 and using else for Fan Only, this will avoid
writing double sided range checks like temp >= 23 && temp <= 28
then printing the mode and target accordingly
*/
import java.util.Scanner;
public class Thermostat{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char season = sc.next().toUpperCase().charAt(0);
        double temp = sc.nextDouble();
        String mode;
        int target;

        switch (season) {
            case 'S':
                if (temp > 28) {
                    mode = "High Cool";
                    target = 22;
                } else if (temp >= 23) {
                    mode = "Eco Cool";
                    target = 25;
                } else {
                    mode = "Fan Only";
                    target = (int) temp;
                }
                break;
            case 'W':
                if (temp < 16) {
                    mode = "High Heat";
                    target = 22;
                } else if (temp <= 22) {
                    mode = "Eco Heat";
                    target = 20;
                } else {
                    mode = "Fan Only";
                    target = (int) temp;
                }
                break;
            default:
                System.out.println("Invalid Season");
                sc.close();
                return;
        }
        System.out.println("Active Mode: " + mode + " | Recommended Target: " + target + " C");
        sc.close();
    }
}
