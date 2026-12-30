class Person {
    String name;
    int age;

     Person(String name, int age) {
         this.name = name;
         this.age = age;
         System.out.println("Person constructor");
     }

     void showPerson() {
         System.out.println("Name: " + name + ", Age: " + age);
     }
}

class Employee extends Person {
    double salary;

     Employee(String name, int age, double salary) {
         super(name, age); // runs Person's constructor first
         this.salary = salary;
         System.out.println("Employee constructor");
     }

     void showEmployee() {
         System.out.println("Salary: " + salary);
     }
}

class Manager extends Employee {
    int teamSize;

     Manager(String name, int age, double salary, int teamSize) {
         super(name, age, salary); // runs Employee's constructor first
         this.teamSize = teamSize;
         System.out.println("Manager constructor");
     }

     void showManager() {
         showPerson(); // inherited from Person
         showEmployee(); // inherited from Employee
         System.out.println("Team size: " + teamSize);
     }
}

public class Main {
    public static void main(String[] args) {
        Manager m = new Manager("Kiran", 40, 95000, 8);
        System.out.println("--- Manager details ---");
        m.showManager();
        System.out.println("Inherited field read directly: m.name = " + m.name);
    }
} // END OF PROGRAM