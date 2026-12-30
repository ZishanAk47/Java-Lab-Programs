class Student {
    String name; // fields (instance variables)
    int rollNo;
    double marks;

    void display() { // method (behaviour)
        System.out.println(rollNo + " | " + name + " | " + marks + " | " + grade());
    }

    char grade() {
        if (marks >= 75) return 'A';
        if (marks >= 60) return 'B';
        return 'C';
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(); // object 1
        s1.name = "Asha";
        s1.rollNo = 101;
        s1.marks = 88.5;

          Student s2 = new Student(); // object 2
          s2.name = "Ravi";
          s2.rollNo = 102;
          s2.marks = 64;

          Student s3 = new Student(); // object 3, fields keep default values
          s1.display();
          s2.display();
          s3.display();
    }
} // END OF PROGRAM