public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, 6, 3, 7, 8};
        int n = arr.length + 1;
        int expected = n * (n + 1) / 2;
        int actual = 0;
        for (int x : arr) {
            actual += x;
        }
        System.out.println("Missing number = " + (expected - actual));
    }
} // END OF PROGRAM