public class Main {
    static void wings(int n, int k) {
        for (int j = 1; j <= k; j++) System.out.print("*");
        for (int s = 1; s <= 2 * (n - k); s++) System.out.print(" ");
        for (int j = 1; j <= k; j++) System.out.print("*");
        System.out.println();
    }

    public static void main(String[] args) {
        int n = 4;
        for (int k = 1; k <= n; k++) wings(n, k);
        for (int k = n; k >= 1; k--) wings(n, k);
    }
} // END OF PROGRAM