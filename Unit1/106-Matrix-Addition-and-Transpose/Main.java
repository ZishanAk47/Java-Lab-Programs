import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{10, 20, 30}, {40, 50, 60}};
        int rows = a.length, cols = a[0].length;

          int[][] sum = new int[rows][cols];
          for (int i = 0; i < rows; i++) {
              for (int j = 0; j < cols; j++) {
                  sum[i][j] = a[i][j] + b[i][j];
              }
          }
          System.out.println("A + B = " + Arrays.deepToString(sum));

          int[][] t = new int[cols][rows]; // sizes are swapped
          for (int i = 0; i < rows; i++) {
              for (int j = 0; j < cols; j++) {
                  t[j][i] = sum[i][j];
              }
          }
          System.out.println("Transpose = " + Arrays.deepToString(t));
    }
} // END OF PROGRAM