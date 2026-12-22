/*here n is the no. of rows and as square matrix is given,
there is only one element per diagonal on every row.
therefore using a single loop from 0 to n-1,
and then directly access the primary diagonal at grid[i][i] and the secondary diagonal at grid[i][n-1-i]
and adding them to separate running sums in one go
*/
public class Diagonals{
    public static void main(String[] args) {
        int[][] grid = {
                {10, 20, 30},
                {40, 50, 60},
                {70, 80, 90}
        };
        int n = grid.length;
        int primary_sum = 0;
        int secondary_sum = 0;

        for (int i = 0; i < n; i++) {
            primary_sum += grid[i][i];
            secondary_sum += grid[i][n - 1 - i];
        }
        System.out.println("Primary Diagonal : " + primary_sum);
        System.out.println("Secondary Diagonal: " + secondary_sum);
    }
}
