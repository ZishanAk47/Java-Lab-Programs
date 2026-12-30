public class Main {
    public static void main(String[] args) {
        // Number to classify.
        int n = -8;

          if (n > 0) {
              System.out.println(n + " is Positive");
          } else if (n < 0) {
              System.out.println(n + " is Negative");
          } else {
              // Not > 0 and not < 0, so it must be 0.
              System.out.println("The number is Zero");
          }
    }
} // END OF PROGRAM