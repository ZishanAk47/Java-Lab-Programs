import java.util.*;

public class Main {
    static void insertAtBottom(Deque<Integer> st, int x) {
        if (st.isEmpty()) {
            st.push(x);
            return;
        }
        int top = st.pop();
        insertAtBottom(st, x);
        st.push(top);
    }

     static void reverse(Deque<Integer> st) {
         if (st.isEmpty()) return;
         int top = st.pop();
         reverse(st);
         insertAtBottom(st, top);
     }

    public static void main(String[] args) {
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 1; i <= 5; i++) st.push(i); // top is 5
        System.out.println("Stack (top first): " + st);
        reverse(st);
        System.out.println("Reversed (top first): " + st);
    }
} // END OF PROGRAM