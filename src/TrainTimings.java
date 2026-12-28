import java.util.Scanner;
public class TrainTimings{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Departure (HH:MM): ");
        String[] timeParts = sc.next().split(":");
        int start_hr= Integer.parseInt(timeParts[0]);
        int start_min= Integer.parseInt(timeParts[1]);

        System.out.print("Travel Duration (minutes): ");
        int duration = sc.nextInt();

        int total_min= (start_hr * 60 + start_min) + duration;

        int days= total_min/ 1440;
        int remaining_min= total_min % 1440;

        int arrival_hour = remaining_min/ 60;
        int arrival_min= remaining_min % 60;

        String label= (days == 1) ? "day" : "days";
        System.out.printf("Arrival Time: %02d:%02d (+%d %s)%n",
                arrival_hour, arrival_min, days, label);

        sc.close();
    }
}

