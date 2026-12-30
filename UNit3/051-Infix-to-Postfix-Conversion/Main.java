import java.util.*;

public class Main {
    static int prec(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
            default: return -1;
        }
    }

     static String toPostfix(String infix) {
         StringBuilder out = new StringBuilder();
         Deque<Character> st = new ArrayDeque<>();
         for (char c : infix.toCharArray()) {
             if (Character.isLetterOrDigit(c)) {
                 out.append(c);
             } else if (c == '(') {
                 st.push(c);
             } else if (c == ')') {
                 while (st.peek() != '(') out.append(st.pop());
                 st.pop(); // remove '('
             } else {
                 while (!st.isEmpty() && (prec(st.peek()) > prec(c)
                          || (prec(st.peek()) == prec(c) && c != '^'))) {
                      out.append(st.pop());
                 }
                 st.push(c);
             }
         }
         while (!st.isEmpty()) out.append(st.pop());
         return out.toString();
     }

    public static void main(String[] args) {
        String[] tests = {"a+b*c", "a+b*(c-d)", "(a+b)*(c+d)", "a^b^c"};
        for (String t : tests) System.out.println(t + " -> " + toPostfix(t));
    }
} // END OF PROGRAM