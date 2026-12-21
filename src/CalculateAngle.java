/* Splitting the hour and min and convert both parts into integers to apply formulas on them
the finding each hand's angle from 12:00 by treating the 12 o'clock mark as 0 degree and calculating how far clockwise each hand has moved
minute hand moves 6 deg per minute, therefor min angle = min x 6
and hour hand moves 30 deg per hour plus 0.5 deg per min. Using hour % 12 to normalize 12:00 (and 24-hour times) back to 0 deg
then taking the absolute difference between the two angles to get the distance between the hands
because two hands divide a 360 deg circle into 2 angles, and check if the difference is greater than 180 deg
if it is then subtract it from 360 deg to get the shorter angle
*/
import java.util.Scanner;
public class CalculateAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String time = sc.next();
        String[] parts = time.split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double minuteAngle = minute * 6.0;
        double hourAngle = (hour % 12) * 30.0 + (minute * 0.5);

        double angle = Math.abs(hourAngle - minuteAngle);
        if (angle > 180.0) {
            angle = 360.0 - angle;
        }

        System.out.printf("Smaller Hand Angle at %s -> %.1f degrees%n", time, angle);

        sc.close();
    }
}
