import java.io.*;

class Address implements Serializable {
    private static final long serialVersionUID = 1L;
    String city;

     Address(String city) {
         this.city = city;
     }
}

class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;
    double salary;
    Address address; // also serialized

     Employee(int id, String name, double salary, Address address) {
         this.id = id;
         this.name = name;
         this.salary = salary;
         this.address = address;
     }

     @Override
     public boolean equals(Object o) {
         if (!(o instanceof Employee)) return false;
         Employee e = (Employee) o;
         return id == e.id && name.equals(e.name) && salary == e.salary
                 && address.city.equals(e.address.city);
     }

     @Override
     public int hashCode() {
         return id;
     }

     public String toString() {
         return id + " " + name + " " + salary + " " + address.city;
     }
}









public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee(7, "Fathima", 75000, new Address("Hyderabad"));
        try (var out = new ObjectOutputStream(new FileOutputStream("emp.ser"))) {
            out.writeObject(e1);
            System.out.println("Serialized: " + e1);
        } catch (IOException ex) {
            System.out.println("Write failed: " + ex);
        }
        try (var in = new ObjectInputStream(new FileInputStream("emp.ser"))) {
            Employee e2 = (Employee) in.readObject();
            System.out.println("Deserialized: " + e2);
            System.out.println("Equal contents? " + e1.equals(e2) + ", same object? "
                    + (e1 == e2));
        } catch (IOException | ClassNotFoundException ex) {
            System.out.println("Read failed: " + ex);
        }
    }
} // END OF PROGRAM