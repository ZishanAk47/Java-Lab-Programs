public class Main {
    public static void main(String[] args) {
        int n = 10;
        long fact = 1; // long holds up to 20!
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        System.out.println(n + "! = " + fact);
    }
} // END OF PROGRAM