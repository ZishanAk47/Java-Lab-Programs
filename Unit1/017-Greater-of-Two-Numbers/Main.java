public class Main {
    public static void main(String[] args) {
        // The two numbers to compare.
        int x = 45;
        int y = 32;

           if (x > y) {
               // Runs when x is bigger.
               System.out.println(x + " is greater than " + y);
           } else if (y > x) {
               // Runs when y is bigger.
               System.out.println(y + " is greater than " + x);
           } else {
               // Neither is bigger, so they must be equal.
               System.out.println("Both numbers are equal");
           }
    }
} // END OF PROGRAM