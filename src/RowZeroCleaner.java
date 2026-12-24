/*• firstly checking if Row 0 or Column 0 originally contains any 0 using firstrow_zero and firstcol_zero,
since those borders are will be overwritten as markers then scanning the inner cells that is r >= 1, c >= 1,
whenever grid[r][c] == 0 then setting grid[r][0] = 0 and grid[0][c] = 0 to flag that row and column then
looping through the inner cells again and turn grid[r][c] to 0 if either its row marker grid[r][0] or
column marker grid[0][c] is 0, finally zeroes out Row 0 or Column 0 if their saved flags were true
then printing the updated rows
*/
import java.util.Arrays;
public class RowZeroCleaner{
    public static void main(String[] args) {
        int[][] grid = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };
        int rows = grid.length;
        int cols = grid[0].length;
        boolean firstrow_zero = false;
        boolean firstcol_zero = false;

        for (int c = 0; c < cols; c++) {
            if (grid[0][c] == 0) firstrow_zero = true;
        }
        for (int r = 0; r < rows; r++) {
            if (grid[r][0] == 0) firstcol_zero = true;
        }
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (grid[r][c] == 0) {
                    grid[r][0] = 0;
                    grid[0][c] = 0;
                }
            }
        }
        for (int r = 1; r < rows; r++) {
            for (int c = 1; c < cols; c++) {
                if (grid[r][0] == 0 || grid[0][c] == 0) {
                    grid[r][c] = 0;
                }
            }
        }
        if (firstrow_zero) {
            for (int c = 0; c < cols; c++) grid[0][c] = 0;
        }
        if (firstcol_zero) {
            for (int r = 0; r < rows; r++) grid[r][0] = 0;
        }
        for (int r = 0; r < rows; r++) {
            System.out.println(Arrays.toString(grid[r]));
        }
    }
}
