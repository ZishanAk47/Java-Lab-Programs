import java.util.*;

public class Main {
    static boolean sameElements(int[] a, int[] b) {
        if (a.length != b.length) return false;
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : a) count.merge(x, 1, Integer::sum);
        for (int x : b) {
            int c = count.getOrDefault(x, 0);
            if (c == 0) return false;
            count.put(x, c - 1);
        }
        return true;
    }

    public static void main(String[] args) {
        int[] a = {3, 5, 2, 5, 1};
        int[] b = {5, 1, 5, 3, 2};
        System.out.println("Same elements (any order)? " + sameElements(a, b));
        System.out.println("Arrays.equals (same order)? " + Arrays.equals(a, b));
    }
} // END OF PROGRAM