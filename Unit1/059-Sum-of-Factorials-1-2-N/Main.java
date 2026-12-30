public class Main {
    public static void main(String[] args) {
        int n = 5;
        long fact = 1;
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            fact *= i; // fact is now i!
            sum += fact;
        }
        System.out.println("1! + 2! + ... + " + n + "! = " + sum);
    }
} // END OF PROGRAM