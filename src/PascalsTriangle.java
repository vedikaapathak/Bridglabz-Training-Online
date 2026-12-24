/* The outer loop looks through all 5 rows whereas the inner loop (c <= r) visits only the valid positions
in each row such as 1 item in row 1, 2 in row 2 etc, if the position is on the far left that is c == 0
or far right that is c == r then it sets the value to 1 or else it will add tri[r-1][c-1] + tri[r-1][c]
from the previous row it will print each no. immediately after calculating it then moving to a new line
after each row finishes
*/
public class PascalsTriangle{
    public static void main(String[] args) {
        int rows = 5;
        int[][] tri= new int[rows][rows];

        for (int r=0; r < rows; r++) {
            for (int c=0; c <= r; c++) {
                if (c==0 || c==r) {
                    tri[r][c] = 1;
                } else {
                    tri[r][c] = tri[r-1][c-1] + tri[r-1][c];
                }
                System.out.print(tri[r][c] + " ");
            }
            System.out.println();
        }
    }
}
