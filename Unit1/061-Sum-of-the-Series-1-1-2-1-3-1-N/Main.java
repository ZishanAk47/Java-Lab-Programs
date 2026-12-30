public class Main {
    public static void main(String[] args) {
        int n = 5;
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += 1.0 / i; // 1 / i would be integer division (0 for i > 1)
        }
        System.out.printf("Sum of %d terms = %.4f%n", n, sum);
    }
} // END OF PROGRAM