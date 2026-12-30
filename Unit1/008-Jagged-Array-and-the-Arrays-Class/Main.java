import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[][] tri = new int[4][]; // number of columns decided per row
        for (int r = 0; r < tri.length; r++) {
            tri[r] = new int[r + 1];
            Arrays.fill(tri[r], r + 1);
        }
        for (int[] row : tri) {
            System.out.println(Arrays.toString(row));
        }

           int[] data = {42, 7, 19, 3, 25};
           Arrays.sort(data);
           System.out.println("Sorted: " + Arrays.toString(data));
           System.out.println("Index of 19: " + Arrays.binarySearch(data, 19));
    }
} // END OF PROGRAM