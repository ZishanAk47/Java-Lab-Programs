public class Main {
    public static void main(String[] args) {
        int a = 12; // binary 1100
        int b = 10; // binary 1010
        System.out.println("a = " + Integer.toBinaryString(a));
        System.out.println("b = " + Integer.toBinaryString(b));
        System.out.println("a & b = " + (a & b) + " (" + Integer.toBinaryString(a & b) + ")");
        System.out.println("a | b = " + (a | b) + " (" + Integer.toBinaryString(a | b) + ")");
        System.out.println("a ^ b = " + (a ^ b) + " (" + Integer.toBinaryString(a ^ b) + ")");
        System.out.println("~a = " + (~a));
        System.out.println("a << 2 = " + (a << 2) + " (multiply by 4)");
        System.out.println("a >> 2 = " + (a >> 2) + " (divide by 4)");
        System.out.println("-16 >> 2 = " + (-16 >> 2) + ", -16 >>> 28 = " + (-16 >>> 28));
        boolean even = (a & 1) == 0; // last bit 0 means even
        System.out.println(a + " is even? " + even);
    }
} // END OF PROGRAM