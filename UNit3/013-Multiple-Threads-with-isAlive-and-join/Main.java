public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread[] workers = new Thread[3];
        for (int i = 0; i < 3; i++) {
            final int ms = (i + 1) * 200;
            workers[i] = new Thread(() -> {
                try {
                    Thread.sleep(ms);
                } catch (InterruptedException e) {
                    return;
                }
                System.out.println(Thread.currentThread().getName() + " done after " + ms
                        + " ms");
            }, "Worker-" + (i + 1));
            workers[i].start();
        }
        for (Thread t : workers) System.out.println(t.getName() + " alive? " + t.isAlive());
        for (Thread t : workers) t.join(); // wait for each worker
        for (Thread t : workers) System.out.println(t.getName() + " alive after join? "
                + t.isAlive());
        System.out.println("Main thread ends last");
    }
} // END OF PROGRAM