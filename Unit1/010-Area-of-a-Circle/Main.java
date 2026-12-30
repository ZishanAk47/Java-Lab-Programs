public class Main {
    public static void main(String[] args) {
        // Radius of the circle; double can hold decimals.
        double radius = 7.0;

          // Math.PI is Java's built-in value of pi (3.14159...).
          double area = Math.PI * radius * radius;

          // %.2f prints 2 digits after the decimal point; %n is a new line.
          System.out.printf("Radius = %.1f%n", radius);
          System.out.printf("Area = %.2f%n", area);
    }
} // END OF PROGRAM