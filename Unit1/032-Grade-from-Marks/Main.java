public class Main {
    public static void main(String[] args) {
        int marks = 82;
        char grade;
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks");
            return; // stop the program early
        } else if (marks >= 90) {
            grade = 'A';
        } else if (marks >= 75) {
            grade = 'B';
        } else if (marks >= 60) {
            grade = 'C';
        } else if (marks >= 40) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        System.out.println("Marks " + marks + " -> Grade " + grade);
    }
} // END OF PROGRAM