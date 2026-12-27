import java.util.HashSet;

public class LongestConsSeq {
    public static void main(String[] args) {
       int[] arr = {100, 4, 200, 1, 3, 2}; 
       HashSet<Integer> set= new HashSet<>();
       for(int i=0;i<arr.length;i++){
    set.add(arr[i]);
       } int maxLength=0;
       for(int num:set){
        if (!set.contains(num-1)) {
            int current=num;
            int length=1;
                 while (current < Integer.MAX_VALUE
                        && set.contains(current + 1)) {
                    current++;
                    length++;
                }
                maxLength=Math.max(maxLength, length);
        }
       }
         System.out.println("Longest sequence length: " + maxLength);
    }
}
// Step-by-step approach
// Time — O(n) average
// 1. Store all numbers in a HashSet.
// 2. Loop through each unique number.
// 3. Check whether number - 1 exists in the set.
// 4. If it doesn’t exist, this number starts a sequence.
// 5. Keep checking number + 1, increasing the sequence length.
// 6. Save the maximum length found.