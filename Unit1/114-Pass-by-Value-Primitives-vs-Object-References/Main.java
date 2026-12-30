class Counter {
    int value;
}

public class Main {
    static void tryChange(int n) {
        n = 100; // changes only the local copy
    }

     static void change(Counter c) {
         c.value = 100; // changes the shared object
     }

     static void reassign(Counter c) {
         c = new Counter(); // the caller's variable is not affected
         c.value = 555;
     }

     public static void main(String[] args) {
         int n = 5;
         tryChange(n);
         System.out.println("primitive after tryChange: " + n);

           Counter ctr = new Counter();
           change(ctr);
           System.out.println("object after change: " + ctr.value);
           reassign(ctr);
           System.out.println("object after reassign: " + ctr.value);
    }
} // END OF PROGRAM