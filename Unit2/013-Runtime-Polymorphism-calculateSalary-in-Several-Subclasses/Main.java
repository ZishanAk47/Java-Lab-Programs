class Employee {
    double base = 30000;

     double calculateSalary() {
         return base;
     }
}

class Manager extends Employee {
    @Override
    double calculateSalary() {
        return base * 2.5;
    }
}

class Developer extends Employee {
    @Override
    double calculateSalary() {
        return base * 1.8 + 5000;
    }
}

class Intern extends Employee {
    @Override
    double calculateSalary() {
        return 15000;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee[] team = {new Manager(), new Developer(), new Intern(), new Employee()};
        double total = 0;
        for (Employee e : team) { // e has type Employee; the object decides
            double s = e.calculateSalary();
            total += s;
            System.out.println(e.getClass().getSimpleName() + " -> " + s);
        }
        System.out.println("Total salary bill = " + total);
    }
} // END OF PROGRAM