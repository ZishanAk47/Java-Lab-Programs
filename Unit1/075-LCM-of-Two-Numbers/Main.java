public class Main {
    public static void main(String[] args) {
        int a = 12;
        int b = 18;
        int x = a, y = b;
        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        int gcd = x;
        long lcm = (long) a / gcd * b;
        System.out.println("LCM(" + a + ", " + b + ") = " + lcm);
    }
} // END OF PROGRAM