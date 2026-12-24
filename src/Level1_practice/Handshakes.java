package Level1_practice;
import java.util.Scanner;
public class Handshakes{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter no. of students: ");
        int students= sc.nextInt();
        int handshakes= (students*(students - 1)) /2;
        System.out.println("The maximum number of possible handshakes is " + handshakes);
    }
}

