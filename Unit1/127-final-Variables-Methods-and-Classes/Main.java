final class Config { // final class: no subclass allowed
    static final int MAX_USERS = 50;
}

class Shape {
    final String unit() { // final method: subclasses cannot override it
        return "cm";
    }
}

class Square extends Shape {
    // String unit() { return "mm"; } // error: unit() in Shape is final
}

public class Main {
    static int twice(final int n) {
        // n = 5; // error: final parameter n may not be assigned
        return n * 2;
    }

     public static void main(String[] args) {
         final double RATE = 7.5;
         // RATE = 8.0; // error: cannot assign a value to final variable RATE
         System.out.println("MAX_USERS = " + Config.MAX_USERS + ", RATE = " + RATE);

          final int[] marks = {50, 60};
          marks[0] = 99; // allowed: the array contents can change
          // marks = new int[3]; // error: the reference itself is final
          System.out.println("marks[0] = " + marks[0]);

          System.out.println("twice(21) = " + twice(21));
          System.out.println("Square unit = " + new Square().unit());
          // class Special extends Config { } // error: cannot inherit from final Config
    }
} // END OF PROGRAM