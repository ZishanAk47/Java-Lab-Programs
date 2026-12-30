import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{7, 8}, {9, 10}, {11, 12}};
        if (a[0].length != b.length) {
            System.out.println("Cannot multiply: columns of A must equal rows of B");
            return;
        }
        int[][] c = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        for (int[] row : c) {
            System.out.println(Arrays.toString(row));
        }
    }
} // END OF PROGRAM