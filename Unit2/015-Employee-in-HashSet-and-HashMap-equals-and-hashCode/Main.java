import java.util.*;

class Employee {
    int id;
    String name;

     Employee(int id, String name) {
         this.id = id;
         this.name = name;
     }

     @Override
     public boolean equals(Object o) {
         if (this == o) return true;
         if (!(o instanceof Employee)) return false;
         Employee e = (Employee) o;
         return id == e.id; // logical identity = same employee id
     }

     @Override
     public int hashCode() {
         return Integer.hashCode(id);
     }

     @Override
     public String toString() {
         return id + ":" + name;
     }
}

public class Main {
    public static void main(String[] args) {
        Set<Employee> set = new HashSet<>();
        set.add(new Employee(1, "Asha"));
        set.add(new Employee(2, "Ravi"));
        boolean added = set.add(new Employee(1, "Asha (duplicate entry)"));
        System.out.println("Duplicate added? " + added);
        System.out.println("Set size = " + set.size() + " -> " + set);

          Map<Employee, String> dept = new HashMap<>();
          dept.put(new Employee(1, "Asha"), "CSE");
          dept.put(new Employee(2, "Ravi"), "ECE");
          Employee key = new Employee(2, "any name"); // a different object, same id
          System.out.println("Lookup id 2 -> " + dept.get(key));
          System.out.println("Contains id 3? " + dept.containsKey(new Employee(3, "x")));
    }
} // END OF PROGRAM