import java.util.*;

public class Main {
    public static void main(String[] args) {
        String input = "42 17 42 8 99 17 8 23";
        Set<Integer> unique = new HashSet<>();
        int dup = 0;
        for (String t : input.split(" ")) {
            if (!unique.add(Integer.parseInt(t))) dup++;
        }
        System.out.println("Input: " + input);
        System.out.println("Duplicates removed: " + dup);
        System.out.println("Unique (sorted, TreeSet): " + new TreeSet<>(unique));
        System.out.println("Unique (descending): " + new TreeSet<>(unique).descendingSet());
    }
} // END OF PROGRAM