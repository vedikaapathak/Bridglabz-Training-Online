import java.util.*;
public class Jersey{
    public static void main(String[] args) {
        int[] tags = {3, 1, 3, 2, 1, 3, 4};
        count_jersey(tags);
    }
    public static void count_jersey(int[] tags) {

        /*Using a LinkedHashMap so that the key is the jersey number and the value is its count
        Unlike a regular HashMap, LinkedHashMap will preserve insertion or arrival order.*/
        Map<Integer, Integer> counts = new LinkedHashMap<>();

        //Looping through every jersey no. in the array
        /*Looking up the current count of tag and defaulting to 0 if seeing it for first time,
        adds 1, and updates the map. */
        for (int tag : tags) {
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }
        /*Looping through unique jersey numbers stored in the map, 
        in the exact order they first appeared. */
        for (int tag : counts.keySet()) {
            System.out.println(tag + " -> " + counts.get(tag) + " player(s)");
        }
    }
}

/*Time complexity:O(n), looping through the array once to count all n tags
Space Complexity: storing each unique jersey number in the map, 
so if there are k distinct numbers, it takes O(k) */