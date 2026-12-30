public class Main {
    public static void main(String[] args) {
        int a = 42;
        int b = 7;
        int c = 19;
        int t;
        // Three compare-and-swap steps put the values in order.
        if (a > b) { t = a; a = b; b = t; }
        if (b > c) { t = b; b = c; c = t; }
        if (a > b) { t = a; a = b; b = t; }
        System.out.println("Ascending: " + a + " " + b + " " + c);
    }
} // END OF PROGRAM