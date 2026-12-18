

public class LinearSearch {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
int target = 30;
for(int i=0;i<arr.length;i++){
    if (arr[i]==target) {
        System.out.println("found");
    }}
    }
}
// Linear Search checks every element one by one. o(n)
// 1. Start from index 0.
// 2. Compare the current element with the target.
// 3. If equal, print its index.
// 4. If not equal, move to the next element.
// 5. If the entire array is checked, report not found.