public class SearchRotatedArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 1, 2, 3};
        int target = 2;

        int left = 0;
        int right = arr.length - 1;
        int answer = -1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                answer = mid;
                break;
            }

            // Left half is sorted
            if (arr[left] <= arr[mid]) {
                if (arr[left] <= target && target < arr[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }
            // Right half is sorted
            else {
                if (arr[mid] < target && target <= arr[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        System.out.println("Index: " + answer);
    }
}

// Approach
// Use Binary Search. At each step, at least one half of the current range is still sorted:
// 1. Find mid.
// 2. Check whether the left half is sorted.
// 3. If it is, decide whether the target lies in that half. Otherwise search the right half.
// 4. If the left half isn’t sorted, the right half must be sorted; decide whether the target lies there.
// This takes O(log n) time and O(1) extra space.