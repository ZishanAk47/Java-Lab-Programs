import java.util.*;

public class Main {
    public static void main(String[] args) {
        int[] a = {8, 7, 2, 5, 3, 1};
        int target = 10;
        Set<Integer> seen = new HashSet<>();
        int pairs = 0;
        for (int x : a) {
            if (seen.contains(target - x)) {
                System.out.println("Pair: (" + (target - x) + ", " + x + ")");
                pairs++;
            }
            seen.add(x);
        }
        System.out.println("Number of pairs with sum " + target + " = " + pairs);
    }
} // END OF PROGRAM