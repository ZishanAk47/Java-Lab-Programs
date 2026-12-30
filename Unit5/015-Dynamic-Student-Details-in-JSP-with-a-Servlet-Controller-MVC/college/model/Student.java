package college.model;

public class Student { // JavaBean: the model
    private final int roll;
    private final String name, branch;
    private final int marks;

     public Student(int roll, String name, String branch, int marks) {
         this.roll = roll;
         this.name = name;
         this.branch = branch;
         this.marks = marks;
     }

     public int getRoll() {
         return roll;
     }

     public String getName() {
         return name;
     }

     public String getBranch() {
         return branch;
     }

    public int getMarks() {
        return marks;
    }
} // END OF FILE

