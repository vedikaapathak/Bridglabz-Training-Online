/* first we will find the smallest no. in that row and then we will check
vertically up and down its column to make sure nothing above or below it is bigger
We will start with the outer for loop that is i = 0 to 2and that visits each of the 3 rows one by one
and for the current row i, we will temporarily assume that the very first no. is the smallest (row_min)
and save its column spot, next we will run a for loop j = 1 to 2 across the rest of that same row
and whenever we spot a number smaller than row_min, we will update row_min to that new smaller number
and update min_col to remember which column it is in
by the time this loop finishes, we have the exact smallest number in that row and its column no.
*/
public class Saddlepoint{
    public static void main(String[] args) {
        int[][] grid = {
                {3, 7, 8},
                {9, 11, 13},
                {15, 16, 17}
        };
        int rows = grid.length;
        int cols = grid[0].length;
        boolean found = false;

        for (int i = 0; i < rows; i++) {
            int row_min = grid[i][0];
            int min_col = 0;
            for (int j = 1; j < cols; j++) {
                if (grid[i][j] < row_min) {
                    row_min = grid[i][j];
                    min_col = j;
                }
            }
            boolean is_colmax = true;
            for (int k = 0; k < rows; k++) {
                if (grid[k][min_col] > row_min) {
                    is_colmax = false;
                    break;
                }
            }
            if (is_colmax) {
                System.out.println("Saddle Point: " + row_min + " at (Row " + (i + 1) + ", Col " + (min_col + 1) + ")");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No Saddle Point found.");
        }
    }
}
