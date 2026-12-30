public class Main {
    public static void main(String[] args) {
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        for (int r = 0; r < m.length; r++) {
            int rowSum = 0;
            for (int c = 0; c < m[r].length; c++) {
                System.out.print(m[r][c] + " ");
                rowSum += m[r][c];
            }
            System.out.println("| row sum = " + rowSum);
        }
        for (int c = 0; c < m[0].length; c++) {
            int colSum = 0;
            for (int r = 0; r < m.length; r++) {
                colSum += m[r][c];
            }
            System.out.print("col" + c + " = " + colSum + " ");
        }
        System.out.println();
    }
} // END OF PROGRAM