class Employee {
    String name;
    String dept;
    double salary;

     Employee(String name) {
         this(name, "Trainee", 15000);
     }

     Employee(String name, String dept) {
         this(name, dept, 30000);
     }

     Employee(String name, String dept, double salary) {
         this.name = name;
         this.dept = dept;
         this.salary = salary;
     }

     void show() {
         System.out.println(name + " | " + dept + " | Rs " + salary);
     }
}

public class Main {
    public static void main(String[] args) {
        new Employee("Arun").show();
        new Employee("Divya", "Testing").show();
        new Employee("Farah", "Development", 65000).show();
    }
} // END OF PROGRAM