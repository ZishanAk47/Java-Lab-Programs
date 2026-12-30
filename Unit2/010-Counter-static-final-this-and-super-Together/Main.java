class BaseCounter {
    void info() {
        System.out.println("BaseCounter.info()");
    }
}

final class Counter extends BaseCounter {
    static int count = 0; // one copy shared by all objects
    final int MAX = 3; // constant
    int id;

     Counter() {
         count++;
         this.id = count; // this = the object being created
     }

     final void show() { // cannot be overridden
         System.out.println("Counter id " + this.id + " of " + count + " (MAX " + MAX + ")");
     }

     @Override
     void info() {
         super.info(); // call the parent's version first
         System.out.println("Counter.info() for id " + id);
     }
}

// class Special extends Counter { } // error: cannot inherit from final Counter

public class Main {
    public static void main(String[] args) {
        Counter a = new Counter();
        Counter b = new Counter();
        Counter c = new Counter();
        a.show();
        c.show();
        System.out.println("Counter.count (through the class) = " + Counter.count);
        b.info();
        // a.MAX = 10; // error: cannot assign a value to final variable MAX
    }
} // END OF PROGRAM