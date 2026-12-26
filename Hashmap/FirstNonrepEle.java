import java.util.HashMap;

public class FirstNonrepEle {
    public static void main(String[] args) {
        int[] arr = {4, 5, 4, 6, 5, 7};
        HashMap<Integer, Integer> count = new HashMap<>();

        // Count each number
        for (int i = 0; i < arr.length; i++) {
            count.put(arr[i], count.getOrDefault(arr[i], 0) + 1);
        }

        // Find the first number with count 1
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            if (count.get(arr[i]) == 1) {
                System.out.println("First non-repeating element: " + arr[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No non-repeating element found");
        }
    }
}
// 1. Use a HashMap to count each value’s frequency.
// 2. Scan the array again from left to right.
// 3. The first value with frequency 1 is the answer.