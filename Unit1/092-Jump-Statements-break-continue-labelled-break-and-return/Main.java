public class Main {
    static int firstNegative(int[] arr) {
        for (int x : arr) {
            if (x < 0) {
                return x; // return leaves the whole method
            }
        }
        return 0;
    }

     public static void main(String[] args) {
         System.out.print("break at 5: ");
         for (int i = 1; i <= 10; i++) {
             if (i == 5) break;
             System.out.print(i + " ");
         }
         System.out.println();

          System.out.print("continue skips multiples of 3: ");
          for (int i = 1; i <= 10; i++) {
              if (i % 3 == 0) continue;
              System.out.print(i + " ");
          }
          System.out.println();

          outer:
          for (int r = 1; r <= 3; r++) {
              for (int c = 1; c <= 3; c++) {
                  if (r * c == 4) {
                      System.out.println("labelled break at r=" + r + ", c=" + c);
                      break outer;
                  }
              }
          }
          System.out.println("First negative: " + firstNegative(new int[]{4, 9, -2, -7}));
    }
} // END OF PROGRAM