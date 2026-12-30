import java.util.*;

class StackOfQueues {
    private Queue<Integer> q1 = new ArrayDeque<>();
    private Queue<Integer> q2 = new ArrayDeque<>();

     void push(int x) {
         q2.add(x);
         while (!q1.isEmpty()) q2.add(q1.remove());
         Queue<Integer> t = q1;
         q1 = q2;
         q2 = t;
     }

     int pop() {
         return q1.remove();
     }

     int top() {
         return q1.peek();
     }

     boolean isEmpty() {
         return q1.isEmpty();
     }
}

public class Main {
    public static void main(String[] args) {
        StackOfQueues s = new StackOfQueues();
        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println("Top = " + s.top());
        System.out.print("Popped:");
        while (!s.isEmpty()) System.out.print(" " + s.pop());
        System.out.println();
    }
} // END OF PROGRAM