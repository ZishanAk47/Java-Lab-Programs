public class Main {
    public static void main(String[] args) {
        int n = 12345;
        int temp = n;
        int rev = 0;
        while (temp > 0) {
            rev = rev * 10 + temp % 10; // shift left and append the digit
            temp /= 10;
        }
        System.out.println("Reverse of " + n + " = " + rev);
    }
} // END OF PROGRAM