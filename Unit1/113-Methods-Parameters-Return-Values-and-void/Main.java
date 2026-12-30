public class Main {
    static int square(int n) { // parameter n, returns an int
        return n * n;
    }

    static double average(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static void printLine(char ch, int count) { // void: returns nothing
        for (int i = 0; i < count; i++) {
            System.out.print(ch);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printLine('=', 20);
        System.out.println("square(7) = " + square(7));
        System.out.printf("average(70, 85, 90) = %.2f%n", average(70, 85, 90));
        System.out.println("isEven(10) = " + isEven(10));
        printLine('-', 20);
    }
} // END OF PROGRAM