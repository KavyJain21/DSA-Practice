import java.util.HashSet;

public class IntersectionArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
int[] b = {2, 4, 6, 8};
        HashSet<Integer> set= new HashSet<>();
    for(int i=0;i<a.length;i++){
        set.add(a[i]);
    }
    for(int i=0;i<b.length;i++){
     if (set.contains(b[i])) {
        System.out.println(b[i]);
        set.remove(b[i]);
     }
    }
    }
}
// Time complexity — O(n + m) average
// 1. Create a HashSet.
// 2. Add all elements of array a to the set.
// 3. Loop through array b.
// 4. Check if the element exists using set.contains().
// 5. If it exists, print it and remove it from the set to avoid printing duplicates.