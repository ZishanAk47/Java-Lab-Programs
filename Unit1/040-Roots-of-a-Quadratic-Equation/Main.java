public class Main {
    public static void main(String[] args) {
        double a = 1;
        double b = -5;
        double c = 6;
        double d = b * b - 4 * a * c; // discriminant
        if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);
            System.out.println("Two real roots: " + r1 + " and " + r2);
        } else if (d == 0) {
            System.out.println("One repeated root: " + (-b / (2 * a)));
        } else {
            double real = -b / (2 * a);
            double imag = Math.sqrt(-d) / (2 * a);
            System.out.printf("Complex roots: %.2f + %.2fi and ", real, imag);
            System.out.printf("%.2f - %.2fi%n", real, imag);
        }
    }
} // END OF PROGRAM