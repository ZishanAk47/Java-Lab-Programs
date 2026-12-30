public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 5;
        int c = 8;
        if (a == b && b == c) {
            System.out.println("Equilateral triangle");
        } else if (a == b || b == c || a == c) {
            System.out.println("Isosceles triangle");
        } else {
            System.out.println("Scalene triangle");
        }
    }
} // END OF PROGRAM