/* First we will find out how many liters of petrol the car needs for the whole trip by fuel = distance / mileage
the multiply those liters by the petrol price to get the total bill.
and then divide that total bill equally among the friends */

public class FuelCost{
    public static void main(String[] args) {
        double distance = 240.0;
        double mileage = 16.0;
        double price = 96.00;
        int friends = 4;

        double fuel = distance / mileage;
        double total_cost = fuel * price;
        double share = total_cost / friends;

        System.out.printf("Fuel Needed    : %.2f L%n", fuel);
        System.out.printf("Total Fuel Cost: Rs %.2f%n", total_cost);
        System.out.printf("Share Per Head : Rs %.2f%n", share);
    }
}
