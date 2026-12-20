public class TemperatureSensor{
    public static void main(String[] args) {
        int[] readings = {4, -15, 6, 9, 7, 11};
        check_temperature(readings);
    }
    /*If the reading is below -10, log it as skipped and continue to the next
    As the reading goes above 8, printing its position and temperature then return to stop
    If the loop ends without returning , printing all safe */

    public static void check_temperature(int[] readings) {
        for (int i = 0; i < readings.length; i++) {
            int temp = readings[i];
            if (temp < -10) {
                System.out.println("Skipped Glitch : " + temp + " C");
                continue;
            }
            if (temp > 8) {
                System.out.println("Danger Spike Halted at Reading #" + (i + 1) + " (" + temp + " C)");
                return;
            }
        }
        System.out.println("All Safe");
    }
}

/*Time Complexity: O(n), If there are n readings it will take n most steps
Space Complexity: O(1), used variables only */