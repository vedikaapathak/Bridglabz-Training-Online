/*program will rotate the array left by k steps in-place
firstly it will reduce k using k % n to handle rotations larger than the array length.
then it will split the array at index k and reverse the first k elements ,then reverse the remaining elements one by one
then reversing the entire combined array that is [20, 10, 60, 50, 40, 30] flips both parts into their exact
left shifted positions that is [30, 40, 50, 60, 10, 20]
*/
import java.util.Arrays;
public class RackRotate{
    public static void main(String[] args) {
        int[] shelf = {10, 20, 30, 40, 50, 60};
        int k = 2;
        int n = shelf.length;

        k = k % n; // Handle k >= n
        reverse(shelf, 0, k - 1);
        reverse(shelf, k, n - 1);
        reverse(shelf, 0, n - 1);
        System.out.println("Updated Shelf: " + Arrays.toString(shelf));
    }
    static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
}
