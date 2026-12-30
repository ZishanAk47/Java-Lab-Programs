public class Main {
    static int divide(int a, int b) {
        return a / b;
    }

    public static void main(String[] args) {
        int[][] pairs = {{10, 2}, {7, 0}, {9, 3}};
        for (int[] p : pairs) {
            try {
                System.out.println("Trying " + p[0] + " / " + p[1]);
                int q = divide(p[0], p[1]);
                System.out.println("Result = " + q); // skipped when divide() fails
            } catch (ArithmeticException e) {
                System.out.println("Caught: " + e);
            }
            System.out.println("-- next pair --");
        }
        System.out.println("End of program reached");
    }
} // END OF PROGRAM