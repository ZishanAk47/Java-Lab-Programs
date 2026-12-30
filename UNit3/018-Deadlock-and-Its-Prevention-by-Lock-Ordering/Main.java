import java.lang.management.*;

public class Main {
    static final Object A = new Object(), B = new Object();
    static final Object A2 = new Object(), B2 = new Object(); // fresh locks for part 2

     static Thread worker(String name, Object first, Object second) {
         Thread t = new Thread(() -> {
             synchronized (first) {
                 pause(100); // makes the bad interleaving certain
                 synchronized (second) {
                     System.out.println(name + " got both locks");
                 }
             }
         }, name);
         t.setDaemon(true);
         return t;
     }

     static void pause(int ms) {
         try {
             Thread.sleep(ms);
         } catch (InterruptedException e) {
             Thread.currentThread().interrupt();
         }
     }

     public static void main(String[] args) throws InterruptedException {
         System.out.println("Part 1: opposite lock order");
         worker("T1", A, B).start();
         worker("T2", B, A).start();
         Thread.sleep(600);
         long[] ids = ManagementFactory.getThreadMXBean().findDeadlockedThreads();
         System.out.println("Deadlocked threads found: " + (ids == null ? 0 : ids.length));

           System.out.println("Part 2: same lock order (A then B)");
           Thread t3 = worker("T3", A2, B2);
           Thread t4 = worker("T4", A2, B2);
           t3.start();
           t4.start();
           t3.join();
           t4.join();
           System.out.println("No deadlock: both threads finished");
    }
} // END OF PROGRAM