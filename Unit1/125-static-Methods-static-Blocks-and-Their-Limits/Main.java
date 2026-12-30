class MathUtil {
    static final double PI_APPROX;

    static { // static block: runs once when the class loads
        PI_APPROX = 22.0 / 7;
        System.out.println("MathUtil loaded");
    }

    static int cube(int n) {
        return n * n * n;
    }
}

public class Main {
    int instanceValue = 7;

    static void staticMethod() {
        // error if uncommented: non-static variable referenced from a static context
        // System.out.println(instanceValue);
        Main obj = new Main();
        System.out.println("Through an object: " + obj.instanceValue);
    }

    public static void main(String[] args) {
        System.out.println("Before using MathUtil");
        System.out.println("cube(3) = " + MathUtil.cube(3));
        System.out.printf("PI approx = %.4f%n", MathUtil.PI_APPROX);
        staticMethod();
    }
} // END OF PROGRAM