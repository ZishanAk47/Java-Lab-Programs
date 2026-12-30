  class Employee {
      String name;
      double basic;

        Employee(String name, double basic) {
            this.name = name;
            this.basic = basic;
        }

        double calculatePay() {
            return basic;
        }

        // Overloaded: same name, different parameter list
        double calculatePay(int bonus) {
            return calculatePay() + bonus;
        }
  }

  class Permanent extends Employee {
      Permanent(String name, double basic) {
          super(name, basic);
      }

        @Override
        double calculatePay() { // basic + 40% allowance
            return basic * 1.40;
        }
  }








class Contract extends Employee {
    int hours;

     Contract(String name, int hours) {
         super(name, 0);
         this.hours = hours;
     }

     @Override
     double calculatePay() { // paid per hour
         return hours * 500.0;
     }
}

public class Main {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Trainee Anu", 20000),
            new Permanent("Permanent Ravi", 50000),
            new Contract("Contract Sam", 120)
        };
        for (Employee e : staff) {
            System.out.println(e.name + " -> pay " + e.calculatePay());
            System.out.println("with bonus 2000 -> " + e.calculatePay(2000));
        }
    }
} // END OF PROGRAM