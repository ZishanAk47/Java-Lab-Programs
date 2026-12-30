import java.util.*;

public class Main {
    static boolean balanced(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                st.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (st.isEmpty()) return false;
                char open = st.pop();
                if ((c == ')' && open != '(') || (c == ']' && open != '[') || (c == '}'
                        && open != '{')) {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        String[] tests = {"{[()()]}", "([)]", "((()", "a(b[c]{d}e)f"};
        for (String t : tests) {
            System.out.println(t + " -> " + (balanced(t) ? "Balanced" : "Not balanced"));
        }
    }
} // END OF PROGRAM