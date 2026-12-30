public class Main {
    public static void main(String[] args) {
        int n = 29;
        boolean prime = n >= 2;
        // Checking up to sqrt(n) is enough: a larger factor pairs with a smaller one.
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                prime = false;
                break; // one factor is enough to decide
            }
        }
        System.out.println(n + (prime ? " is Prime" : " is not Prime"));
    }
} // END OF PROGRAM