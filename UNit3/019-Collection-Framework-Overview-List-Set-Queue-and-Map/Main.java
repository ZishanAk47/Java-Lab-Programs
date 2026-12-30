import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Java", "C", "Python", "Java"));
        list.add("Go");
        list.remove("C");
        System.out.println("List: " + list + ", contains Python? " + list.contains("Python")
                + ", index 0 = " + list.get(0));

           Set<String> set = new TreeSet<>(list); // duplicates removed, sorted
           set.add("Ada");
           System.out.println("Set: " + set);

           Queue<String> queue = new ArrayDeque<>();
           queue.offer("first");
           queue.offer("second");
           queue.offer("third");
           System.out.println("Queue poll -> " + queue.poll() + ", peek -> " + queue.peek()
                   + ", left " + queue);

           Map<String, Integer> map = new TreeMap<>();
           map.put("Ravi", 81);
           map.put("Asha", 92);
           map.put("John", 75);
           map.remove("John");
           for (Map.Entry<String, Integer> e : map.entrySet()) {
               System.out.println("Map: " + e.getKey() + " -> " + e.getValue());
           }
           System.out.println("Asha's marks: " + map.get("Asha") + ", has key Zoya? "
                   + map.containsKey("Zoya"));
    }
} // END OF PROGRAM