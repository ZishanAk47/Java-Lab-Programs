public class Main {
    public static void main(String[] args) {
        int n = 28;
        int sum = 0;
        for (int i = 1; i < n; i++) { // proper factors exclude n itself
            if (n % i == 0) {
                 sum += i;
            }
        }
        if (sum == n && n > 0) {
            System.out.println(n + " is a Perfect number");
        } else {
            System.out.println(n + " is not a Perfect number (sum = " + sum + ")");
        }
    }
} // END OF PROGRAM