public class Main {
    public static void main(String[] args) {
        // Number to be tested.
        int n = 15;

          // n % 3 == 0 means no remainder when divided by 3.
          // && means BOTH conditions must be true.
          if (n % 3 == 0 && n % 5 == 0) {
              System.out.println(n + " is divisible by both 3 and 5");
          } else {
              System.out.println(n + " is NOT divisible by both 3 and 5");
          }
    }
} // END OF PROGRAM