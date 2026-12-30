import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = {10, 5, 2, 7, 1, 9};
        int k = 15;
        Map<Integer, Integer> first = new HashMap<>();
        first.put(0, -1); // prefix sum 0 before index 0
        int sum = 0, best = 0, start = -1;
        for (int j = 0; j < a.length; j++) {
            sum += a[j];
            if (first.containsKey(sum - k) && j - first.get(sum - k) > best) {
                 best = j - first.get(sum - k);
                 start = first.get(sum - k) + 1;
            }
            first.putIfAbsent(sum, j);
        }
        if (best == 0) {
            System.out.println("No subarray has sum " + k);
        } else {
            int[] sub = Arrays.copyOfRange(a, start, start + best);
            System.out.println("Longest length = " + best + " -> " + Arrays.toString(sub));
        }
    }
} // END OF PROGRAM