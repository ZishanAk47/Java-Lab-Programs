class Student {
    private String name;
    private int marks; // cannot be changed directly from outside

    public Student(String name) {
        this.name = name;
    }

    public void setMarks(int marks) {
        if (marks < 0 || marks > 100) {
            System.out.println("Rejected invalid marks: " + marks);
            return;
        }
        this.marks = marks;
    }

    public int getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student("Kiran");
        s.setMarks(86);
        s.setMarks(150);
        // s.marks = 150; // compile error: marks has private access in Student
        System.out.println(s.getName() + " has " + s.getMarks() + " marks");
    }
} // END OF PROGRAM