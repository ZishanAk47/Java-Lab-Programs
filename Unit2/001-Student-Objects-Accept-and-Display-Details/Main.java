class Student {
    private int roll;
    private String name;
    private double cgpa;

     Student(int roll, String name, double cgpa) {
         this.roll = roll;
         this.name = name;
         this.cgpa = cgpa;
     }

     double getCgpa() {
         return cgpa;
     }

     void display() {
         System.out.println("Roll: " + roll + ", Name: " + name + ", CGPA: " + cgpa);
     }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Asha", 8.7);
        Student s2 = new Student(102, "Ravi", 7.9);
        Student s3 = new Student(103, "Meera", 9.1);
        Student[] all = {s1, s2, s3};
        for (Student s : all) {
            s.display();
        }
        double total = 0;
        for (Student s : all) {
            total += s.getCgpa();
        }
        double avg = total / all.length;
        System.out.printf("Average CGPA of %d students = %.2f%n", all.length, avg);
    }
} // END OF PROGRAM