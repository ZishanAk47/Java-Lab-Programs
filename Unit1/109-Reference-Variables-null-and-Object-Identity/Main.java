class Box {
    int length;
}

public class Main {
    public static void main(String[] args) {
        Box b1 = new Box();
        b1.length = 10;
        Box b2 = b1; // b2 refers to the SAME object
        b2.length = 25;
        System.out.println("b1.length = " + b1.length + " (changed through b2)");
        System.out.println("b1 == b2 ? " + (b1 == b2));

          Box b3 = new Box();
          b3.length = 25;
          System.out.println("b1 == b3 ? " + (b1 == b3) + " (different objects, same value)");

          Box b4 = null; // refers to no object
          if (b4 == null) {
              System.out.println("b4 is null; b4.length would throw NullPointerException");
          }
    }
} // END OF PROGRAM