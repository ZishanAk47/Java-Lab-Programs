import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = {4, 5, 2, 25, 7, 3};
        int[] nge = new int[a.length];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = a.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= a[i]) st.pop();
            nge[i] = st.isEmpty() ? -1 : st.peek();
            st.push(a[i]);
        }
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i] + " -> " + nge[i]);
        }
    }
} // END OF PROGRAM