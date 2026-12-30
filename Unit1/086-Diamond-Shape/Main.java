public class Main {
    static void row(int n, int i) {
        for (int s = 1; s <= n - i; s++) {
            System.out.print(" ");
        }
        for (int j = 1; j <= 2 * i - 1; j++) {
            System.out.print("*");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int n = 4;
        for (int i = 1; i <= n; i++) {
            row(n, i); // upper half
        }
        for (int i = n - 1; i >= 1; i--) {
            row(n, i); // lower half
        }
    }
} // END OF PROGRAM