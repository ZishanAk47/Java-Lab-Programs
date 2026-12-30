import java.util.*;

class QueueOfStacks {
    private Deque<Integer> in = new ArrayDeque<>();
    private Deque<Integer> out = new ArrayDeque<>();

     void enqueue(int x) {
         in.push(x);
     }

     int dequeue() {
         if (out.isEmpty()) {
             while (!in.isEmpty()) out.push(in.pop());
         }
         return out.pop();
     }

     boolean isEmpty() {
         return in.isEmpty() && out.isEmpty();
     }
}

public class Main {
    public static void main(String[] args) {
        QueueOfStacks q = new QueueOfStacks();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        System.out.println("Dequeued " + q.dequeue());
        q.enqueue(40);
        System.out.print("Remaining in order:");
        while (!q.isEmpty()) System.out.print(" " + q.dequeue());
        System.out.println();
    }
} // END OF PROGRAM