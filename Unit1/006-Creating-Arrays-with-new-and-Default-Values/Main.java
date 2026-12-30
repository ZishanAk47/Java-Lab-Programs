import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] squares = new int[5]; // all elements start at 0
        double[] prices = new double[3]; // 0.0
        boolean[] flags = new boolean[2]; // false
        String[] names = new String[2]; // null
        System.out.println(Arrays.toString(squares) + " " + Arrays.toString(prices));
        System.out.println(Arrays.toString(flags) + " " + Arrays.toString(names));

          for (int i = 0; i < squares.length; i++) {
              squares[i] = (i + 1) * (i + 1);
          }
          System.out.println("Squares: " + Arrays.toString(squares));

          int[] alias = squares; // same array, two names
          int[] copy = Arrays.copyOf(squares, squares.length); // a real copy
          alias[0] = 100;
          System.out.println("After alias[0] = 100:");
          System.out.println("squares[0] = " + squares[0] + ", copy[0] = " + copy[0]);
    }
} // END OF PROGRAM