import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>(List.of(35, 78, 22, 91, 40, 18));
        Iterator<Integer> it = marks.iterator();
        while (it.hasNext()) {
            int m = it.next();
            if (m < 40) it.remove(); // safe removal of failing marks
        }
        System.out.println("After Iterator.remove(): " + marks);

          List<Integer> copy = new ArrayList<>(List.of(35, 78, 22, 91, 40, 18));
          try {
              for (Integer m : copy) {
                  if (m < 40) copy.remove(m); // modifies the list behind the iterator's back
              }
          } catch (ConcurrentModificationException e) {
              System.out.println("Removal inside for-each -> ConcurrentModificationException");
          }

          copy.removeIf(m -> m < 40);
          System.out.println("After removeIf(): " + copy);
    }
} // END OF PROGRAM