class Downloader extends Thread {
    Downloader() {
        super("Downloader");
    }

     @Override
     public void run() {
         for (int i = 1; i <= 3; i++) {
             System.out.println(getName() + ": part " + i);
             try {
                 Thread.sleep(100);
             } catch (InterruptedException e) {
                 return;
             }
         }
     }
}

class Uploader implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName() + ": part " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Downloader(); // way 1
        Thread t2 = new Thread(new Uploader(), "Uploader"); // way 2
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("Both tasks finished");
    }
} // END OF PROGRAM