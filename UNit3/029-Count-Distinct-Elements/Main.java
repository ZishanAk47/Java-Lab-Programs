import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = {5, 3, 5, 9, 3, 3, 1};
        Set<Integer> set = new HashSet<>();
        for (int x : a) {
            set.add(x); // add() returns false for a duplicate
        }
        System.out.println("Distinct count = " + set.size());
        System.out.println("Distinct (sorted) = " + new TreeSet<>(set));
    }
} // END OF PROGRAM