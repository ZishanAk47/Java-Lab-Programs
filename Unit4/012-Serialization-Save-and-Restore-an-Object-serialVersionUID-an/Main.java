import java.io.*;

class Student implements Serializable {
    private static final long serialVersionUID = 1L; // class version
    String name;
    int marks;
    transient String password; // not serialized
    static String college = "LIET"; // static: not part of the object

     Student(String name, int marks, String password) {
         this.name = name;
         this.marks = marks;
         this.password = password;
     }

     public String toString() {
         return name + ", marks " + marks + ", password " + password;
     }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Student s = new Student("Asha", 91, "secret123");
        System.out.println("Before saving: " + s);
        FileOutputStream fos = new FileOutputStream("student.ser");
        try (ObjectOutputStream out = new ObjectOutputStream(fos)) {
            out.writeObject(s);
        }
        System.out.println("Saved to student.ser (" + new File("student.ser").length()
                + " bytes)");
        FileInputStream fis = new FileInputStream("student.ser");
        try (ObjectInputStream in = new ObjectInputStream(fis)) {
            Student back = (Student) in.readObject();
            System.out.println("After loading: " + back);
            System.out.println("Same object? " + (back == s) + ", college = "
                    + Student.college);
        }
    }
} // END OF PROGRAM