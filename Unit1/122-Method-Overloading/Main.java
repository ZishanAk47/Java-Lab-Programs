public class Main {
    static double area(double radius) {
        return Math.PI * radius * radius; // circle
    }

    static int area(int side) {
        return side * side; // square
    }

    static int area(int length, int breadth) {
        return length * breadth; // rectangle
    }

    static double area(double base, double height, boolean triangle) {
        return 0.5 * base * height;
    }

    static void show(long x) {
        System.out.println("show(long) called with " + x);
    }

    public static void main(String[] args) {
        System.out.printf("Circle r=7: %.2f%n", area(7.0));
        System.out.println("Square 5: " + area(5));
        System.out.println("Rectangle 4x6: " + area(4, 6));
        System.out.println("Triangle 10, 3: " + area(10, 3, true));
        show(42); // int 42 is promoted to long because no show(int) exists
    }
} // END OF PROGRAM