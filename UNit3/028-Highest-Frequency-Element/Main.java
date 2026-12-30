import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = {4, 1, 2, 2, 4, 4, 3, 2, 4};
        Map<Integer, Integer> freq = new LinkedHashMap<>();
        for (int x : a) {
            freq.merge(x, 1, Integer::sum); // same as getOrDefault + 1
        }
        int best = a[0], bestCount = 0;
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (e.getValue() > bestCount) {
                best = e.getKey();
                bestCount = e.getValue();
            }
        }
        System.out.println("Frequencies: " + freq);
        System.out.println("Highest frequency element: " + best + " (" + bestCount
                + " times)");
    }
} // END OF PROGRAM