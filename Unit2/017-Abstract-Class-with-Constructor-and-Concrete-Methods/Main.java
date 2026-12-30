abstract class Exam {
    String subject;

     Exam(String subject) {
         this.subject = subject;
         System.out.println("Exam constructor for " + subject);
     }

     abstract void questions();

     abstract int evaluate();

     final void conduct() { // fixed order of steps
         System.out.println("Conducting " + subject + " exam");
         questions();
         System.out.println("Marks: " + evaluate());
     }
}

class Theory extends Exam {
    Theory() {
        super("Java Theory");
    }

     void questions() {
         System.out.println("- Answer 5 of 8 questions");
     }

     int evaluate() {
         return 68;
     }
}

class Lab extends Exam {
    Lab() {
        super("Java Lab");
    }

     void questions() {
         System.out.println("- Write and run 2 programs");
     }

     int evaluate() {
         return 45;
     }
}

public class Main {
    public static void main(String[] args) {
        Exam[] exams = {new Theory(), new Lab()};
        for (Exam e : exams) {
            e.conduct();
        }
    }
} // END OF PROGRAM