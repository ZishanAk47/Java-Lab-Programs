public class Main {
    static void upAndDown(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n + " "); // printed on the way down: n, n-1, ...
        upAndDown(n - 1);
        System.out.print(n + " "); // printed on the way back: 1, 2, ...
    }

    public static void main(String[] args) {
        upAndDown(5);
        System.out.println();
    }
} // END OF PROGRAM