
public class BinarySearch {
   public static void main(String[] args) {
    int[] arr = {10, 20, 30, 40, 50};
int target = 40;
int left=0;
int right=arr.length-1;

for(int i=0;i<arr.length;i++){
    int mid=(left+right)/2;
    if (target==arr[mid]) {
        System.out.println(mid);
        return;
    }else if(target>arr[mid]){
        left=mid+1;
    }else{
   right=mid-1;
    }
}
        System.out.println("Element not found");
   } 
}
// O(log n)
// Set left to the first index and right to the last.
// Find the middle index.
// If the middle value equals the target, return that index.
// If the target is smaller, search the left half.
// If the target is larger, search the right half.
// If left passes right, the target isn’t in the array.