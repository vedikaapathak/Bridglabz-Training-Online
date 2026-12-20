public class DispatchHub{
    public static void main(String[] args) {

        /*Finding the missing seal by subtracting the sum of the scanned seals 
        from the expected sum of 1 to n sequence */

        int[] seals = {1, 2, 4, 5, 6};
        int n = seals.length + 1;
        int expectedSum = n * (n + 1) / 2; // using gauss formula
        int actualSum = 0;
        
        for (int i = 0; i < seals.length; i++) {
            actualSum += seals[i];
        }

        int missingSeal = expectedSum - actualSum;
        System.out.println("Missing Seal Number: " + missingSeal);
    }
}
/*Time complexity:O(n), looping through the seals once to calculate actual sum
and expected sum is calculated in O(1) using guass's formula
Space Complexity: O(1), uses few variables only */