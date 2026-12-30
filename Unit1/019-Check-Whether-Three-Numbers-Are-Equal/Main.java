public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;
        int c = 5;
        // a == b and b == c together mean all three are equal.
        if (a == b && b == c) {
            System.out.println("All three numbers are equal");
        } else {
            System.out.println("The numbers are not all equal");
        }
    }
} // END OF PROGRAM