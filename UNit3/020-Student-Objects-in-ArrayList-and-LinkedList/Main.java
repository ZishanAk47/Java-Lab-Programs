import java.util.*;

class Student {
    int roll;
    String name;

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    public String toString() {
        return roll + "-" + name;
    }
}

public class Main {
    static void demo(String label, List<Student> list) {
        list.add(new Student(1, "Asha"));
        list.add(new Student(3, "John"));
        list.add(1, new Student(2, "Ravi")); // insert at index 1
        System.out.println(label + " after inserts: " + list);
        list.removeIf(s -> s.roll == 3); // delete
        int pos = -1;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).name.equals("Ravi")) pos = i; // search
        }
        System.out.println(label + " after delete: " + list + ", Ravi at index " + pos);
    }

    public static void main(String[] args) {
        demo("ArrayList", new ArrayList<>());
        LinkedList<Student> ll = new LinkedList<>();
        demo("LinkedList", ll);
        ll.addFirst(new Student(0, "Zoya")); // Deque operations
        ll.removeLast();
        System.out.print("LinkedList traversal:");
        for (Student s : ll) System.out.print(" " + s);
        System.out.println();
    }
} // END OF PROGRAM