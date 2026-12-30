public class Main {
    public static void main(String[] args) {
        int a = 84;
        int b = 36;
        int x = a, y = b;
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        System.out.println("GCD(" + a + ", " + b + ") = " + x);
    }
} // END OF PROGRAM