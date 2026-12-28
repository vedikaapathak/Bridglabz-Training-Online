public class SumRecursion{
    public static void main(String[] args) {
        int[] numbers = {1,2,3,4,5,6,7,8,9,10};

        int total = Sum(numbers, 0);
        System.out.println("Sum of the 10 elements is: " + total);
    }
    public static int Sum(int[] arr, int index) {
        if (index == arr.length) {
            return 0;
        }
        return arr[index] + Sum(arr, index + 1);
    }
}

