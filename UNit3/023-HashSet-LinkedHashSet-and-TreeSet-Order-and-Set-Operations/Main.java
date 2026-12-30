import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> words = List.of("pear", "apple", "mango", "kiwi", "apple");
        System.out.println("HashSet: " + new HashSet<>(words));
        System.out.println("LinkedHashSet: " + new LinkedHashSet<>(words));
        System.out.println("TreeSet: " + new TreeSet<>(words));

          Set<Integer> a = new TreeSet<>(List.of(1, 2, 3, 4, 5));
          Set<Integer> b = new TreeSet<>(List.of(4, 5, 6, 7));
          Set<Integer> union = new TreeSet<>(a);
          union.addAll(b);
          Set<Integer> inter = new TreeSet<>(a);
          inter.retainAll(b);
          Set<Integer> diff = new TreeSet<>(a);
          diff.removeAll(b);
          System.out.println("A = " + a + ", B = " + b);
          System.out.println("Union " + union + ", Intersection " + inter + ", A - B " + diff);

          TreeSet<Integer> marks = new TreeSet<>(List.of(35, 48, 62, 77, 91));
          System.out.println("first " + marks.first() + ", last " + marks.last());
          System.out.println("below 60 " + marks.headSet(60) + ", 60 and above "
                  + marks.tailSet(60));
          System.out.println("ceiling(50) " + marks.ceiling(50) + ", floor(50) "
                  + marks.floor(50));
    }
} // END OF PROGRAM