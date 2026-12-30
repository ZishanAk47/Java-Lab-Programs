public class Main {
    public static void main(String[] args) {
        int n = 98765;
        int temp = n;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10; // last digit
            sum += digit;
            temp /= 10; // remove last digit
        }
        System.out.println("Sum of digits of " + n + " = " + sum);
    }
} // END OF PROGRAM