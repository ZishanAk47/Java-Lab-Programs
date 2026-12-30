public class Main {
    public static void main(String[] args) {
        int rows = 4;
        int cols = 7;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                boolean border = (i == 1 || i == rows || j == 1 || j == cols);
                System.out.print(border ? "*" : " ");
            }
            System.out.println();
        }
    }
} // END OF PROGRAM