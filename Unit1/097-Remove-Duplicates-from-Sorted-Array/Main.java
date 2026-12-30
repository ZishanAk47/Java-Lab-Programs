public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 3, 3, 3, 4, 5, 5};
        int k = 0; // arr[0..k] holds the unique values
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[k]) {
                k++;
                arr[k] = arr[i];
            }
        }
        System.out.print("Unique count = " + (k + 1) + ": ");
        for (int i = 0; i <= k; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
} // END OF PROGRAM