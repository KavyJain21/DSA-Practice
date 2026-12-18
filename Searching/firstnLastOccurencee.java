

public class firstnLastOccurencee {
    public static void main(String[] args) {
      int[] arr = {1, 2, 2, 2, 3, 4};
int target = 2; 
int left=0;
int right=arr.length-1;
int ans=-1;
int last=-1;
     while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                ans = mid;
                right = mid - 1; // search left
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
           left = 0;
        right = arr.length - 1;
 while (left <= right) {
    int mid = left + (right - left) / 2;
     if (arr[mid] == target) {
        last = mid;       // save this matching index
        left = mid + 1;
  }else if(arr[mid] < target){
    left=mid+1;
  }else{
    right=mid-1;
  }
}    System.out.println("First occurrence: " + ans);
        System.out.println("Last occurrence: " + last);
    }
    
}
// O(log n)
// We can use Binary Search twice:
// - For the first occurrence, when we find the target, save its index and keep searching to the left.
// - For the last occurrence, when we find it, save its index and keep searching to the right.
// - If the target isn’t present, the result stays -1.