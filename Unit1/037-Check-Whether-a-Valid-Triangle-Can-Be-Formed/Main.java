public class Main {
    public static void main(String[] args) {
        int a = 3;
        int b = 4;
        int c = 5;
        // Triangle inequality: the sum of any two sides must exceed the third.
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println(a + ", " + b + ", " + c + " can form a triangle");
        } else {
            System.out.println(a + ", " + b + ", " + c + " cannot form a triangle");
        }
    }
} // END OF PROGRAM