package college.records;

public class Student {
    public String college = "LIET"; // visible everywhere
    protected String dept = "CSE"; // same package + subclasses
    int roll; // default: same package only
    private int marks = 86; // this class only
    private String name;

     public Student(int roll, String name) {
         this.roll = roll;
         this.name = name;
     }

     public void show() {
         System.out.println("Roll " + roll + ", " + name + ", " + dept + ", marks " + marks);
     }

     char grade() {
         return marks >= 85 ? 'A' : 'B';
     }

    public char getGrade() {
        return grade();
    }
} // END OF FILE

