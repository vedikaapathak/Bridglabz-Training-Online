/*Using one outer loop to go row by row that is 1 to 4 and two inner loops inside it for:
first one to print 4-i spaces (" ") to center the row.
second inner loop to print 2*r-1 stars right after the spaces
then printing a newline at the end of each row
*/
public class StarPattern{
    public static void main(String[] args) {
        int rows = 4;

        for (int i=1; i<=rows; i++) {
            for (int s=1; s<=rows-i; s++) {
                System.out.print(" ");
            }
            for (int star=1; star<=2*i-1; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
