public class Main {
    public static void main(String[] args) {
        int n = 9474;
        int k = String.valueOf(n).length(); // number of digits
        int temp = n;
        long sum = 0;
        while (temp > 0) {
            int d = temp % 10;
            long power = 1;
            for (int i = 1; i <= k; i++) {
                power *= d;
            }
            sum += power;
            temp /= 10;
        }
        String verdict = (sum == n) ? " is Armstrong" : " is not Armstrong";
        System.out.println(n + verdict);
    }
} // END OF PROGRAM