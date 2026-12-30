public class Main {
    public static void main(String[] args) {
        int a = 45;
        int b = 78;
        int c = 23;
        // Start by assuming a is the largest, then challenge it.
        int largest = a;
        if (b > largest) {
            largest = b;
        }
        if (c > largest) {
            largest = c;
        }
        System.out.println("Largest of " + a + ", " + b + ", " + c + " = " + largest);
    }
} // END OF PROGRAM