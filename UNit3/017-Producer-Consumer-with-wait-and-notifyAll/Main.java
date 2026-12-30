import java.util.*;

class Buffer {
    private final Queue<Integer> items = new LinkedList<>();
    private final int capacity = 2;

     synchronized void put(int x) throws InterruptedException {
         while (items.size() == capacity) wait(); // buffer full
         items.add(x);
         System.out.println("Produced " + x + " (buffer " + items.size() + ")");
         notifyAll();
     }

     synchronized int take() throws InterruptedException {
         while (items.isEmpty()) wait(); // buffer empty
         int x = items.remove();
         System.out.println("Consumed " + x + " (buffer " + items.size() + ")");
         notifyAll();
         return x;
     }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Buffer buf = new Buffer();
        int[] total = {0};
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) buf.put(i);
            } catch (InterruptedException e) {
                return;
            }
        });
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) total[0] += buf.take();
            } catch (InterruptedException e) {
                return;
            }
        });
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("Total consumed = " + total[0]);
    }
} // END OF PROGRAM