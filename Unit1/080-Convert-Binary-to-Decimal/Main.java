public class Main {
    public static void main(String[] args) {
        long binary = 101101;
        long temp = binary;
        int decimal = 0;
        int base = 1; // 2^0
        while (temp > 0) {
            int bit = (int) (temp % 10);
            decimal += bit * base;
            base *= 2;
            temp /= 10;
        }
        System.out.println(binary + " in decimal = " + decimal);
    }
} // END OF PROGRAM