import java.util.*;

public class Main {
    public static void main(String[] args) {
        String text = "the cat and the dog and the bird";
        Map<String, Integer> freq = new HashMap<>();
        for (String w : text.toLowerCase().split("\\s+")) freq.merge(w, 1, Integer::sum);
        for (Map.Entry<String, Integer> e : new TreeMap<>(freq).entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }
        System.out.println("keySet: " + new TreeSet<>(freq.keySet()));

           Vector<String> v = new Vector<>(List.of("red", "green", "blue")); // modern: ArrayList
           Enumeration<String> en = v.elements(); // modern: Iterator
           System.out.print("Vector via Enumeration:");
           while (en.hasMoreElements()) System.out.print(" " + en.nextElement());
           System.out.println();

           Stack<Integer> st = new Stack<>(); // modern: ArrayDeque
           st.push(1);
           st.push(2);
           st.push(3);
           System.out.println("Stack pop -> " + st.pop() + ", peek -> " + st.peek());

           Hashtable<String,
                   Integer> ht = new Hashtable<>(); // modern: HashMap / ConcurrentHashMap
           ht.put("CSE", 120);
           ht.put("ECE", 60);
           System.out.println("Hashtable get CSE -> " + ht.get("CSE") + ", size " + ht.size());
           // ht.put(null, 1); // NullPointerException: Hashtable allows no null key
    }
} // END OF PROGRAM