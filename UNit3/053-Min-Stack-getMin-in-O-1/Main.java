import java.util.*;

class MinStack {
    private Deque<Integer> st = new ArrayDeque<>();
    private Deque<Integer> mins = new ArrayDeque<>();

     void push(int x) {
         st.push(x);
         mins.push(mins.isEmpty() ? x : Math.min(x, mins.peek()));
     }

     int pop() {
         mins.pop();
         return st.pop();
     }

     int getMin() {
         return mins.peek();
     }
}

public class Main {
    public static void main(String[] args) {
        MinStack s = new MinStack();
        int[] values = {5, 3, 7, 2, 8};
        for (int v : values) {
            s.push(v);
            System.out.println("push " + v + " -> min = " + s.getMin());
        }
        for (int i = 0; i < 3; i++) {
            int p = s.pop();
            System.out.println("pop " + p + " -> min = " + s.getMin());
        }
    }
} // END OF PROGRAM