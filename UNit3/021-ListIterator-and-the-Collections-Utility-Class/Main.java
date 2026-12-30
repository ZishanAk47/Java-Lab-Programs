import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("ravi", "asha", "john", "asha"));
        ListIterator<String> it = names.listIterator();
        while (it.hasNext()) {
            String n = it.next();
            it.set(n.substring(0, 1).toUpperCase() + n.substring(1)); // capitalise
        }
        System.out.print("Backwards:");
        while (it.hasPrevious()) System.out.print(" " + it.previous());
        System.out.println();

           Collections.sort(names);
           System.out.println("Sorted " + names);
           Collections.reverse(names);
           System.out.println("Reversed " + names);
           System.out.println("max " + Collections.max(names) + ", min "
                   + Collections.min(names) + ", frequency(Asha) "
                   + Collections.frequency(names, "Asha"));

           List<String> ro = Collections.unmodifiableList(names);
           try {
               ro.add("Zoya");
           } catch (UnsupportedOperationException e) {
               System.out.println("Read-only list: add() not allowed");
           }
    }
} // END OF PROGRAM