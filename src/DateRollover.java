/* calculating tomorrows date by finding the max no. of days in the current month and rolling the date forward if needed
splitting the input into three no.s that is day, month, and year
to find month length we will assume the month has 31 days, if the month is april, june, sept, or nov it will change the limit to 30.
if it is February it will check for a leap year to decide between 28 or 29 days
then adding 1 to the day. If the new day goes past the month's limit, it resets the day to 1 and adds 1 to the month.
if the month goes past 12 that is Dec, it resets the month to 1 and adds 1 to the year
*/
import java.util.Scanner;
public class DateRollover {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useDelimiter("[-\\s]+"); // automatically splits input by '-' or spaces

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();
        int maxDays = 31;

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        } else if (month == 2) {
            boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            maxDays = isLeap ? 29 : 28;
        }
        if (++day > maxDays) {
            day = 1;
            if (++month > 12) {
                month = 1;
                year++;
            }
        }
        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);
        sc.close();
    }
}
