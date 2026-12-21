public class PeakElement {
    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 4, 2};

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
                left = mid + 1;  // rising: search right
            } else {
                right = mid;     // falling or peak: keep mid
            }
        }

        System.out.println("Peak element: " + arr[left]);
        System.out.println("Peak index: " + left);
    }
}
// Approach
// Use Binary Search on the slope:
// - If arr[mid] < arr[mid + 1], the values are rising, so a peak exists to the right.
// - Otherwise, a peak exists at mid or to the left.
// - Keep narrowing the range until left == right; that index is a peak.
// Time complexity: O(log n). Extra space: O(1).