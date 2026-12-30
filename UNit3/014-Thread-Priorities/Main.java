public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("MIN = " + Thread.MIN_PRIORITY + ", NORM = "
                + Thread.NORM_PRIORITY + ", MAX = " + Thread.MAX_PRIORITY);
        int[] pr = {Thread.MIN_PRIORITY, Thread.NORM_PRIORITY, Thread.MAX_PRIORITY};
        Thread[] ts = new Thread[3];
        for (int i = 0; i < 3; i++) {
            ts[i] = new Thread(() -> {
                long sum = 0;
                for (int k = 0; k < 2_000_000; k++) sum += k % 7;
                Thread t = Thread.currentThread();
                System.out.println(t.getName() + " (priority " + t.getPriority()
                        + ") finished, sum " + sum);
            }, "T" + (i + 1));
            ts[i].setPriority(pr[i]);
            System.out.println(ts[i].getName() + " priority set to " + ts[i].getPriority());
        }
        for (Thread t : ts) t.start();
        for (Thread t : ts) t.join();
        System.out.println("The finishing order above may change from run to run.");
    }
} // END OF PROGRAM