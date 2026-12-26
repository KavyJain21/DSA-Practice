import java.util.HashSet;

public class Duplicates {
   public static void main(String[] args) {
      int[] arr = {2, 3, 2, 5, 3, 2};
         HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> printed = new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(!seen.add(arr[i]) && printed.add(arr[i])){
                System.out.println(i);
            }
        }

   } 
}
// Algorithmv O(n)
// 1. Create an empty HashSet<Integer>.
// 2. Create another set to remember which duplicates you’ve already printed.
// 3. Visit every array element.
// 4. If adding the element to the first set fails, it’s a duplicate.
// 5. Print it only if adding it to the duplicate set succeeds.