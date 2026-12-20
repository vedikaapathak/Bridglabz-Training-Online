public class Student{
    public static void main(String[] args) {
        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };
        print_avg(marks);
    }
    //Using two different loops as we just need to print the avg and do not need to store them
    public static void print_avg(int[][] marks) {
        int row = marks.length;
        int col = marks[0].length;

        //In first loop, looping row by row to add up each student's marks and print their avg
        //For each student
        for (int i = 0; i < row; i++) {
            double row_sum = 0;
            for (int j = 0; j < col; j++) {
                row_sum += marks[i][j];
            }
            System.out.printf("Student %d Avg: %.2f", (i + 1), row_sum / col);
            if (i < row-1) {
                System.out.print(" | ");
            }
        }
        System.out.println();

        //Then flipping loop to go column by column, adding each subject's marks and printing its avg 
        // For each subject
        for (int j = 0; j < col; j++) {
            double col_sum = 0;
            for (int i = 0; i < row; i++) {
                col_sum += marks[i][j];
            }
            System.out.printf("Subject %d Avg: %.2f", (j + 1), col_sum / row);
            if (j < col-1) {
                System.out.print(" | ");
            }
        }
        System.out.println();
    }
}

/*Time Complexity: visiting every cell once for student averages and once for subject averages
that is 2 x n x m, therefore O(nxm)
Space Complexity: O(1), no extra array or memory is used*/