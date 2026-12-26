
import java.util.HashMap;

public class freequencies {
    public static void main(String[] args) {
       int[] arr = {2, 3, 2, 5, 3, 2};
        HashMap<Integer, Integer> frequency = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if (frequency.containsKey(arr[i])) {
               frequency.put(arr[i], frequency.get(arr[i])+1);
            }else{
             frequency.put(arr[i], 1);
            }
        }System.out.println(frequency);
    }
}
// 1. Create an empty HashMap to store each number and its count.
// 2. Go through the array one number at a time.
// 3. For each number:
//    - If it’s already in the map, increase its count by 1.
//    - If it isn’t there yet, add it with count 1.
// 4. After processing the array, print each number and its count.
