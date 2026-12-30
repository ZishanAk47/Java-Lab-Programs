public class Main {
    public static void main(String[] args) {
        int n = 45;
        String binary = "";
        int temp = n;
        if (temp == 0) {
            binary = "0";
        }
        while (temp > 0) {
            binary = (temp % 2) + binary; // put the new bit in front
            temp /= 2;
        }
        System.out.println(n + " in binary = " + binary);
        System.out.println("Check with Integer.toBinaryString: " + Integer.toBinaryString(n));
    }
} // END OF PROGRAM