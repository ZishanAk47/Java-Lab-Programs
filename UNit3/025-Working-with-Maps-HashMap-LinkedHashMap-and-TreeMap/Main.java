import java.util.*;

public class Main {
    public static void main(String[] args) {
        String[] names = {"Ravi", "Asha", "John", "Meera"};
        int[] marks = {81, 92, 75, 88};
        Map<String, Integer> hash = new HashMap<>(), linked = new LinkedHashMap<>(),
                tree = new TreeMap<>();
        for (int i = 0; i < names.length; i++) {
            hash.put(names[i], marks[i]);
            linked.put(names[i], marks[i]);
            tree.put(names[i], marks[i]);
        }
        System.out.println("HashMap: " + hash);
        System.out.println("LinkedHashMap: " + linked);
        System.out.println("TreeMap: " + tree);

           tree.put("Ravi", 85); // replaces the old value
           tree.putIfAbsent("Asha", 0); // ignored: key exists
           System.out.println("get(Zoya) = " + tree.get("Zoya") + ", getOrDefault = "
                   + tree.getOrDefault("Zoya", -1));
           System.out.println("keySet " + tree.keySet() + ", values " + tree.values());
           int total = 0;
           for (Map.Entry<String, Integer> e : tree.entrySet()) total += e.getValue();
           System.out.println("Total = " + total + ", has value 92? " + tree.containsValue(92));

           TreeMap<String, Integer> tm = (TreeMap<String, Integer>) tree;
           System.out.println("firstKey " + tm.firstKey() + ", lastKey " + tm.lastKey()
                   + ", before J " + tm.headMap("J"));
    }
} // END OF PROGRAM