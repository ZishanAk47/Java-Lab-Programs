public class Main {
    public static void main(String[] args) {
        int n = 4096;
        int place = 1;
        // Find the largest power of 10 not bigger than n.
        while (place * 10 <= n) {
            place *= 10;
        }
        int temp = n;
        while (place > 0) {
            System.out.print(temp / place + " ");
            temp %= place;
            place /= 10;
        }
        System.out.println();
    }
} // END OF PROGRAM