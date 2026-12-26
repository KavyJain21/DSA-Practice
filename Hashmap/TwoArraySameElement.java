import java.util.HashMap;

public class TwoArraySameElement {
    public static void main(String[] args) {
        int[] a = {1, 2, 2, 3};
int[] b = {2, 3, 2, 1};
  
if(a.length!=b.length){
   System.out.println("noo");
   return ;
}
 HashMap<Integer, Integer> frequency = new HashMap<>();
 for(int value:a){
    frequency.put(value,frequency.getOrDefault(value,0)+1);
 }
   for (int value : b) {
            if (!frequency.containsKey(value) || frequency.get(value) == 0) {
                System.out.println("Arrays do not have the same elements");
                return;
            }  frequency.put(value, frequency.get(value) - 1);
    }
        System.out.println("Arrays have the same elements");
}
}
// 1. If the arrays have different lengths, return false.
// 2. Create an empty HashMap for value frequencies.
// 3. Go through the first array and add 1 to each value’s count.
// 4. Go through the second array:
//    - If a value isn’t in the map, return false.
//    - Otherwise, subtract 1 from its count.
// 5. If every value matches, return true.