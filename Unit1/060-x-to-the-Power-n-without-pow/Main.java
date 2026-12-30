public class Main {
    public static void main(String[] args) {
        double x = 2;
        int n = 10;
        double result = 1;
        for (int i = 1; i <= Math.abs(n); i++) {
            result *= x;
        }
        if (n < 0) {
            result = 1 / result;
        }
        System.out.println(x + " ^ " + n + " = " + result);
    }
} // END OF PROGRAM