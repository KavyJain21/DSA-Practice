
public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 8, 10};
int target = 10;
   int left=0;
    int right=arr.length-1;
   
    while (left<right) {
         int sum=arr[left]+arr[right];
        if (sum==target) {
        System.out.println("found:"+ arr[left] + "&"+arr[right] );
        break;
    }else if(sum<target){
        left++;
    }else{
        right--;
    }  
    }
  
    }
}
// 1. Set left = 0 and right = arr.length - 1.
// 2. Calculate sum = arr[left] + arr[right].
// 3. If sum == target, you found the pair.
// 4. If sum < target, move left++ to get a larger value.
// 5. If sum > target, move right-- to get a smaller value.
// 6. Repeat while left < right.
// Time — O(n)