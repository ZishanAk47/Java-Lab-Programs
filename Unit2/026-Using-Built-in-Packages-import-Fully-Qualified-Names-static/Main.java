import java.util.ArrayList;
import java.util.*;
import static java.lang.Math.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> subjects = new ArrayList<>(); // java.util.ArrayList
        subjects.add("Java");
        subjects.add("DBMS");
        Collections.sort(subjects); // from java.util.*
        System.out.println("Subjects: " + subjects);

          java.time.LocalDate d = java.time.LocalDate.of(2026, 1, 26); // fully qualified
          System.out.println("Date: " + d + ", day: " + d.getDayOfWeek());

          System.out.println("sqrt(144) = " + sqrt(144)); // static import
          System.out.printf("PI = %.4f%n", PI);
    }
} // END OF PROGRAM