

public class ContainerWithMostWateer {
    public static void main(String[] args) {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
          int left=0;
        int right=height.length-1;
        int maxArea=0;
        while (left<right) {
            
        
        int width=right-left;
        int h=Math.min(height[left], height[right]);
        int area=width*h;
        maxArea=Math.max(maxArea, area);
        if (height[left]<height[right]) {
            left++;
        }else{
            right--;
        }
        }
        System.out.println("Maximum area: " + maxArea);
    }
}
// 1. Set left = 0 and right = height.length - 1.
// 2. Calculate the width using right - left.
// 3. Find the smaller height.
// 4. Calculate the area and update maxArea.
// 5. Move the pointer with the smaller height inward.
// 6. Repeat while left < right. O(n)