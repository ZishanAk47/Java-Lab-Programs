public class Main {
    public static void main(String[] args) {
        int marks = 87;
        double d = marks; // widening: int -> double, automatic
        System.out.println("int to double: " + d);

           double price = 99.99;
           int rupees = (int) price; // narrowing: needs a cast, decimals are cut
           System.out.println("(int) 99.99 = " + rupees);

           int big = 300;
           byte small = (byte) big; // 300 does not fit in a byte, so it wraps around
           System.out.println("(byte) 300 = " + small);

           byte a = 10, b = 20;
           int sum = a + b; // byte + byte is promoted to int
           System.out.println("byte + byte = " + sum);

           char ch = 'A';
           int code = ch; // a char is stored as a number (Unicode)
           char next = (char) (code + 1);
           System.out.println("Code of A = " + code + ", next char = " + next);

           System.out.println("7 / 2 = " + (7 / 2) + ", 7 / 2.0 = " + (7 / 2.0));
     }
} // END OF PROGRAM