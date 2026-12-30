public class Main {
    static int product(int n) {
        if (n < 10) {
            return n; // base case: one digit
        }
        return (n % 10) * product(n / 10); // recursive case
    }

    public static void main(String[] args) {
        int n = 234;
        System.out.println("Product of digits of " + n + " = " + product(n));
    }
} // END OF PROGRAM