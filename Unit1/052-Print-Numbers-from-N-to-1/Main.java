public class Main {
    public static void main(String[] args) {
        int n = 10;
        int i = n;
        // while loop: check first, then run the body.
        while (i >= 1) {
            System.out.print(i + " ");
            i--; // without this line the loop would never end
        }
        System.out.println();
    }
} // END OF PROGRAM