/* Firstly initializing a 3x3 2D integer array matrix to read the 9 user inputs via nested for loops
setting the first rows sum as the benchmark target and assuming validity with a boolean flag is_magic = true
and initializing dia1 and dia2 to 0 for the two diagonals. Then an outer for loop iterates i from 0 to 2
resetting row_sum and col_sum to 0 each time while an inner for loop (j from 0 to 2) simultaneously sums
row i (grid[i][j]) and column i (grid[j][i]) triggering an immediate break if either fails to match target
otherwise adding the main (grid[i][i]) and anti-diagonal (grid[i][2 - i]) elements then after the loop completes
it checks if both diagonals also match target and prints whether the matrix is a valid magic square
*/
import java.util.Scanner;
public class MagicSquare{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] grid = new int[3][3];

        System.out.println("Enter 3x3 grid:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        int target = grid[0][0] + grid[0][1] + grid[0][2];
        boolean is_magic = true;

        int dia1 = 0;
        int dia2 = 0;

        for (int i = 0; i < 3; i++) {
            int row_sum = 0;
            int col_sum = 0;

            for (int j = 0; j < 3; j++) {
                row_sum += grid[i][j];
                col_sum += grid[j][i];
            }
            if (row_sum != target || col_sum != target) {
                is_magic = false;
                break;
            }
            dia1 += grid[i][i];
            dia2 += grid[i][2 - i];
        }
        if (is_magic && (dia1 != target || dia2 != target)) {
            is_magic = false;
        }
        if (is_magic) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + target + ")");
        } else {
            System.out.println("Not Magic");
        }
        sc.close();
    }
}
