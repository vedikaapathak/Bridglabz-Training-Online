/* checking from the largest flag that is 4 down to the smallest 1
Whenever code >= flag that permission is included record Yes and then subtracting the flag from code
*/
import java.util.Scanner;
public class PermissionCode{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int code = sc.nextInt();

        String delete = "No", edit = "No", view = "No";

        if (code >= 4) {
            delete = "Yes";
            code -= 4;
        }
        if (code >= 2) {
            edit = "Yes";
            code -= 2;
        }
        if (code >= 1) {
            view = "Yes";
            code -= 1;
        }

        System.out.println("View: " + view + " | Edit: " + edit + " | Delete: " + delete);
        sc.close();
    }
}
