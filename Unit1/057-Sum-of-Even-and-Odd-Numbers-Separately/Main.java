public class Main {
    public static void main(String[] args) {
        int n = 10;
        int evenSum = 0, oddSum = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                evenSum += i;
            } else {
                oddSum += i;
            }
        }
        System.out.println("Even sum = " + evenSum + ", Odd sum = " + oddSum);
    }
} // END OF PROGRAM