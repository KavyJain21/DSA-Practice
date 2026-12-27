package Hashmap2;
import java.util.HashMap;

public class twosum {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
int target = 9;
HashMap<Integer,Integer>Sum=new HashMap<>();
   for (int i = 0; i < arr.length; i++) {
int complement=target-arr[i];
if (Sum.containsKey(complement)) {
     System.out.println((complement)+","+ arr[i]);
}Sum.put(arr[i], i);
}
    }
}
// Scan the array once using a HashMap:
// 1. For each number, calculate target - number (the complement needed).
// 2. Check whether that complement is already in the map.
// 3. If found, you have the pair.
// 4. Otherwise, store the current number and its index.