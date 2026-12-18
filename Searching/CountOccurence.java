

public class CountOccurence {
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
  } int count=0;
   count=last-ans+1;
System.out.println(count);
}
}
// : O(log n)
// Since the array is sorted, use Binary Search to find:
// 1. The first index of the target.
// 2. The last index of the target.
// 3. Calculate the count:count = last - first + 1