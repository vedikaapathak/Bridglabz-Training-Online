/*here a and b will hold the two input matrices and result will store the final sums
To compute the values, we will first use two nested for loops to read the elements of a and b
then three nested for loops for the multiplication, wherein the outer loop will select the row in a
the middle loop will select the column in b and the innermost loop will traverse across that row
and down that column simultaneously to multiply matching pairs (a[r][k] * b[k][c]) and add them into result[r][c]
 then finally one for loop iterates through the rows of result to print the completed product matrix
 */
import java.util.Arrays;
import java.util.Scanner;
public class Multiplication{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] result = new int[2][2];

        System.out.println("Enter 2x2 matrix A:");
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                a[r][c] = sc.nextInt();
            }
        }
        System.out.println("Enter 2x2 matrix B:");
        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                b[r][c] = sc.nextInt();
            }
        }

        for (int r = 0; r < 2; r++) {
            for (int c = 0; c < 2; c++) {
                for (int k = 0; k < 2; k++) {
                    result[r][c] += a[r][k] * b[k][c];
                }
            }
        }
        System.out.println("Product matrix:");
        for (int r = 0; r < 2; r++) {
            System.out.println(Arrays.toString(result[r]));
        }
        sc.close();
    }
}
