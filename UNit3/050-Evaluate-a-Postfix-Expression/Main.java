import java.util.*;

public class Main {
    static int evaluate(String expr) {
        Deque<Integer> st = new ArrayDeque<>();
        for (String tok : expr.trim().split(" ")) {
            if (tok.matches("-?\\d+")) {
                st.push(Integer.parseInt(tok));
                continue;
            }
            int b = st.pop(), a = st.pop(); // order matters for - and /
            switch (tok) {
                case "+": st.push(a + b); break;
                case "-": st.push(a - b); break;
                case "*": st.push(a * b); break;
                case "/": st.push(a / b); break;
                default: throw new IllegalArgumentException("Bad token " + tok);
            }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        String e1 = "5 3 + 8 2 - *";
        String e2 = "2 3 1 * + 9 -";
        System.out.println(e1 + " = " + evaluate(e1));
        System.out.println(e2 + " = " + evaluate(e2));
    }
} // END OF PROGRAM