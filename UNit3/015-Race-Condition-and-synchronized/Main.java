class UnsafeCounter {
    int count = 0;

     void increment() {
         count++; // read-modify-write: not atomic
     }
}

class SafeCounter {
    int count = 0;

     synchronized void increment() { // one thread at a time
         count++;
     }
}

public class Main {
    static void runTwo(Runnable task) throws InterruptedException {
        Thread a = new Thread(task);
        Thread b = new Thread(task);
        a.start();
        b.start();
        a.join();
        b.join();
    }

     public static void main(String[] args) throws InterruptedException {
         UnsafeCounter u = new UnsafeCounter();
         runTwo(() -> {
             for (int i = 0; i < 100_000; i++) u.increment();
         });
         System.out.println("Without synchronized: " + u.count + " (expected 200000)");

          SafeCounter s = new SafeCounter();
          runTwo(() -> {
              for (int i = 0; i < 100_000; i++) s.increment();
          });
          System.out.println("With synchronized: " + s.count + " (expected 200000)");
    }
} // END OF PROGRAM