import java.util.*;

class Employee implements Comparable<Employee> {
    int id;
    String name;
    double salary;

     Employee(int id, String name, double salary) {
         this.id = id;
         this.name = name;
         this.salary = salary;
     }

     @Override
     public int compareTo(Employee other) { // natural order: by id
         return Integer.compare(this.id, other.id);
     }

     @Override
     public String toString() {
         return id + "-" + name + "-" + (int) salary;
     }
}

public class Main {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(103, "Meera", 72000));
        list.add(new Employee(101, "Zaid", 55000));
        list.add(new Employee(102, "Anil", 91000));

          Collections.sort(list);
          System.out.println("By id (Comparable): " + list);

          Collections.sort(list, Comparator.comparing(e -> e.name));
          System.out.println("By name (Comparator): " + list);

          list.sort(Comparator.comparingDouble((Employee e) -> e.salary).reversed());
          System.out.println("By salary, highest first: " + list);
    }
} // END OF PROGRAM