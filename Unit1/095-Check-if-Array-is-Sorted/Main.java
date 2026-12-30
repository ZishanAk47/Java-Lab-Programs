public class Main {
    public static void main(String[] args) {
        int[] arr = {3, 8, 8, 15, 21};
        boolean sorted = true;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            }
        }
        System.out.println(sorted ? "Array is sorted" : "Array is not sorted");
    }
} // END OF PROGRAM