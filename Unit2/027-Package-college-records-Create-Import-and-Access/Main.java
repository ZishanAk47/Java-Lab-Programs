import college.records.Student;

public class Main {
    public static void main(String[] args) {
        Student s = new Student(501, "Fathima");
        System.out.println("College: " + s.college); // public field: OK
        s.show(); // public method: OK
        // System.out.println(s.roll); // error: roll is not public in Student
        // System.out.println(s.marks); // error: marks has private access in Student
        // s.grade(); // error: grade() is not public in Student
        System.out.println("Accessed through a public method: grade = " + s.getGrade());
    }
} // END OF PROGRAM