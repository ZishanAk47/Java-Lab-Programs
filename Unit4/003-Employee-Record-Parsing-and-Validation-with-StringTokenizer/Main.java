import java.util.*;

class Employee {
    int id;
    String name;
    double salary;

     Employee(int id, String name, double salary) {
         this.id = id;
         this.name = name;
         this.salary = salary;
     }

     public String toString() {
         return "Employee[id=" + id + ", name=" + name + ", salary=" + salary + "]";
     }
}

public class Main {
    static Employee parse(String line) {
        StringTokenizer st = new StringTokenizer(line, "|");
        if (st.countTokens() != 3) {
            throw new IllegalArgumentException("expected 3 fields, found "
                    + st.countTokens());
        }
        int id = Integer.parseInt(st.nextToken().trim());
        String name = st.nextToken().trim();
        double salary = Double.parseDouble(st.nextToken().trim());
        if (name.isEmpty()) throw new IllegalArgumentException("name is empty");
        if (salary < 0) throw new IllegalArgumentException("salary cannot be negative");
        return new Employee(id, name, salary);
    }

    public static void main(String[] args) {
        String[] lines = {"101|Asha|55000", "102|Ravi", "10x|John|40000", "104|Meera|-500",
                "105|Kiran|62000.50"};
        for (String line : lines) {
            try {
                System.out.println("OK " + parse(line));
            } catch (NumberFormatException e) {
                System.out.println("INVALID " + line + " -> not a number: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("INVALID " + line + " -> " + e.getMessage());
            }
        }
    }
} // END OF PROGRAM