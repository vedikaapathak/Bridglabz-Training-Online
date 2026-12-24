/*•  Traversing the grid while d_row and d_col will store the 4 clockwise moves that is Right, Down, Left, Up
then in each of the 9 steps that is rows * cols, it will record the current cell, mark it visited and look at the next cell that is next_r, next_c
if the next step goes out of bounds or lands on a visited cell then direction = (direction + 1) % 4 then will turn right before moving forward.
then recalculate the next spot.And move r and c to that valid next spot
*/
import java.util.ArrayList;
import java.util.List;

public class Spiraltraversing{
    public static void main(String[] args) {
        int[][] grid = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        List<Integer> spiralOrder = new ArrayList<>();
        int[] d_row = {0, 1, 0, -1};
        int[] d_col = {1, 0, -1, 0};

        int r = 0, c = 0, direction = 0;

        for (int i = 0; i < rows * cols; i++) {
            spiralOrder.add(grid[r][c]);
            visited[r][c] = true;

            int next_r = r + d_row[direction];
            int next_c = c + d_col[direction];

            if (next_r < 0 || next_r >= rows || next_c < 0 || next_c >= cols || visited[next_r][next_c]) {
                direction = (direction + 1) % 4;
                next_r = r + d_row[direction];
                next_c = c + d_col[direction];
            }

            r = next_r;
            c = next_c;
        }
        System.out.println("Spiral Order: " + spiralOrder);
    }
}
