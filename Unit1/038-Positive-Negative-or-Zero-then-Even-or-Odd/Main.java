public class Main {
    public static void main(String[] args) {
        int n = -14;
        if (n == 0) {
            System.out.println("Zero");
        } else {
            String sign = (n > 0) ? "Positive" : "Negative";
            // Nested decision: parity is checked only for non-zero numbers.
            if (n % 2 == 0) {
                 System.out.println(n + " is " + sign + " and Even");
            } else {
                 System.out.println(n + " is " + sign + " and Odd");
            }
        }
    }
} // END OF PROGRAM