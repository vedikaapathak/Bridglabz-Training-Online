import java.util.Scanner;
public class PerimeterSum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows and columns: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] grid = new int[rows][cols];
        System.out.println("Enter elements:");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = sc.nextInt();
            }
        }
        int border_sum = 0;
        int interior_sum = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (r == 0 || r == rows - 1 || c == 0 || c == cols - 1) {
                    border_sum += grid[r][c];
                } else {
                    interior_sum += grid[r][c];
                }
            }
        }
        System.out.println("Outer Border Sum: " + border_sum);
        System.out.println("Interior Sum : " + interior_sum);
        sc.close();
    }
}

