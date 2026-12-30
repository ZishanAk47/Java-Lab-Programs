import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, -2, 5, 1};
        int k = 6;
        Map<Integer, Integer> seen = new HashMap<>();
        seen.put(0, 1); // empty prefix
        int sum = 0, count = 0;
        for (int x : a) {
            sum += x;
            count += seen.getOrDefault(sum - k, 0);
            seen.merge(sum, 1, Integer::sum);
        }
        System.out.println("Array: " + Arrays.toString(a) + ", K = " + k);
        System.out.println("Subarrays with sum K: " + count);
    }
} // END OF PROGRAM