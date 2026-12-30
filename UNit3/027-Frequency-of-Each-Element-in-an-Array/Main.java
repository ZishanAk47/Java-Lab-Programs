import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 10, 30, 20, 10, 40};
        Map<Integer, Integer> freq = new LinkedHashMap<>(); // keeps first-seen order
        for (int x : a) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            System.out.println(e.getKey() + " occurs " + e.getValue() + " time(s)");
        }
    }
} // END OF PROGRAM