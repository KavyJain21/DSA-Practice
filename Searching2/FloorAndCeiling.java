public class FloorAndCeiling {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int target = 5;

        int left = 0;
        int right = arr.length - 1;
        int floor = -1;
        int ceiling = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                floor = arr[mid];
                ceiling = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floor = arr[mid];  // possible floor
                left = mid + 1;
            } else {
                ceiling = arr[mid]; // possible ceiling
                right = mid - 1;
            }
        }

        System.out.println("Floor: " + floor);
        System.out.println("Ceiling: " + ceiling);
    }
}