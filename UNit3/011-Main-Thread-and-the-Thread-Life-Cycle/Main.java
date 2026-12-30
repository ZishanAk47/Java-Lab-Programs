public class Main {
    static volatile boolean go = false;

     public static void main(String[] args) throws InterruptedException {
         Thread main = Thread.currentThread();
         System.out.println("Main thread: name = " + main.getName() + ", priority = "
                 + main.getPriority());

           Thread worker = new Thread(() -> {
               while (!go) {
                   Thread.onSpinWait(); // wait until main says go (keeps the thread RUNNABLE)
               }
               try {
                   Thread.sleep(400); // TIMED_WAITING
               } catch (InterruptedException e) {
                   System.out.println("interrupted");
               }
           }, "Worker-1");

           System.out.println("After new: " + worker.getState());
           worker.start();
           System.out.println("After start: " + worker.getState());
           go = true;
           Thread.sleep(150);
           System.out.println("While asleep: " + worker.getState());
           worker.join();
           System.out.println("After join: " + worker.getState());
    }
} // END OF PROGRAM