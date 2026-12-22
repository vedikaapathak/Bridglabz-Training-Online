/*To shift all non zero items to the front while preserving their relative order
therefore using pointer pos starting at index 0 to track where the next valid item should go
in the first pass I will iterate through the array whenever I find a non zero element
and place it at row[pos] and increment pos. Once all non zero elements are compacted at the front
a second loop will fill the remaining indices from pos to the end of the array with 0
*/
import java.util.Arrays;
public class InventoryShelf{
    public static void main(String[] args) {
        int[] row = {0, 14, 0, 28, 9, 0, 35};
        int pos = 0;
        for (int i = 0; i < row.length; i++) {
            if (row[i] != 0) {
                row[pos] = row[i];
                pos++;
            }
        }
        while (pos < row.length) {
            row[pos] = 0;
            pos++;
        }
        System.out.println("Compacted Row: " + Arrays.toString(row));
    }
}
