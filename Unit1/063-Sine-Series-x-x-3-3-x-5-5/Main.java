public class Main {
    public static void main(String[] args) {
        double degrees = 30;
        double x = Math.toRadians(degrees);
        double term = x; // first term
        double sum = x;
        for (int k = 1; k < 10; k++) {
            // next term from the previous one
            term = term * (-x * x) / ((2 * k) * (2 * k + 1));
            sum += term;
        }
        System.out.printf("Series sin(%.0f) = %.6f%n", degrees, sum);
        System.out.printf("Math.sin(%.0f) = %.6f%n", degrees, Math.sin(x));
    }
} // END OF PROGRAM