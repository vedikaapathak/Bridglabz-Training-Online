/* Solving this in two steps, firstly calculating transpose by Swapping grid[i][j] with grid[j][i]
for every cell above the main diagonal (j > i) then the old left column (1, 4, 7) becomes the
new top row (1, 4, 7). Why j = i + 1? starting j after i ensures we only touch the upper triangle once
Looping over the whole grid would swap each pair twice, therefore putting everything back where it started
Secondly reversing each row, for each row i, using two pointers left = 0 and right = n - 1 that move inward
toward e/o, swapping grid[i][left] and grid[i][right] until left >= right
this will put the transposed rows into their true clockwise order [1, 4, 7] becomes [7, 4, 1]
*/
import java.util.Arrays;
public class Ninetydegree{
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int n = grid.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = grid[i][j];
                grid[i][j] = grid[j][i];
                grid[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = grid[i][left];
                grid[i][left] = grid[i][right];
                grid[i][right] = temp;
                left++;
                right--;
            }
        }
        System.out.println("Rotated 90 Clockwise:");
        for (int i = 0; i < n; i++) {
            System.out.println(Arrays.toString(grid[i]));
        }
    }
}
