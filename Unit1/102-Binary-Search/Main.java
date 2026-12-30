public class Main {
    public static void main(String[] args) {
        int[] arr = {5, 12, 19, 27, 34, 48, 61, 77};
        int key = 48;
        int low = 0, high = arr.length - 1, index = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2; // avoids overflow of (low + high)
            if (arr[mid] == key) {
                 index = mid;
                 break;
            } else if (arr[mid] < key) {
                 low = mid + 1;
            } else {
                 high = mid - 1;
            }
        }
        if (index >= 0) {
            System.out.println(key + " found at index " + index);
        } else {
            System.out.println(key + " not found");
        }
    }
} // END OF PROGRAM