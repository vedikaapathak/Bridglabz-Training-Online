package Level2_practice;
import java.util.Scanner;
public class Totalincome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter the bonus: ");
        double bonus = sc.nextDouble();

        double total_income = salary + bonus;
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + total_income);
    }
}
