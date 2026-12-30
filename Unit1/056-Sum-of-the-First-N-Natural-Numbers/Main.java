public class Main {
    public static void main(String[] args) {
        int n = 100;
        int sum = 0; // accumulator starts at 0
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.println("Sum using loop = " + sum);
        System.out.println("Sum using formula = " + n * (n + 1) / 2);
    }
} // END OF PROGRAM