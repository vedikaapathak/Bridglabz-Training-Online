public class Electricity{
    public static void main(String[] args) {
        int[] units = {180,220,195,310,275,200};

        /*Going through the six numbers and as we see each month, we will add its units 
        to a running total and then check if it surpasses the highest reading.
        once the loop ends, divide total by six to get average */
    
        int total = 0;
        int highest_month = 1;
        int max_units = units[0];
        for (int i = 0; i < units.length; i++) {
            total += units[i];
            if (units[i] > max_units) {
                max_units = units[i];
                highest_month = i+1;
            }
        }
        /*then going through the list again and whenever a month's reading is higher 
        than average we will increase the counter by 1 */

        double avg = (double) total / units.length;
        int above_avgcount = 0;
        for (int u : units) {
            if (u > avg) {
                above_avgcount++;
            }
        }
        System.out.printf("6-Month Average   : %.2f units%n", avg);
        System.out.printf("Peak Month        : Month %d (%d units)%n", highest_month, max_units);
        System.out.printf("Above-Average Mos : %d%n", above_avgcount);
    }
}

/*Time Complexity: O(n) as we go through the array two times in two different loops, 
one to find sum and peak and one to count months above average 
Space Complexity: O(1), used only variables*/