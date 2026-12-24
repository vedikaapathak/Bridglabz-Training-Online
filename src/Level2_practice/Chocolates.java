package Level2_practice;
import java.util.Scanner;
public class Chocolates{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no. of chocolates: ");
        int chocolates = sc.nextInt();
        System.out.print("Enter no. of children: ");
        int children = sc.nextInt();

        int chocolates_per_child = chocolates / children;
        int remaining_chocolates = chocolates % children;

        System.out.println("The number of chocolates each child gets is " + chocolates_per_child +
                " and the number of remaining chocolates are " + remaining_chocolates);
    }
}
