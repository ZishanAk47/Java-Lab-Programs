public class Main {
    public static void main(String[] args) {
        int[] marks = {78, 91, 66, 85, 70}; // declaration + creation + initialization

          System.out.println("Number of students: " + marks.length);
          for (int i = 0; i < marks.length; i++) { // index runs 0 .. length-1
              System.out.println("marks[" + i + "] = " + marks[i]);
          }

          int total = 0;
          for (int m : marks) { // for-each: read every element
              total += m;
          }
          double average = (double) total / marks.length;
          System.out.println("Total = " + total);
          System.out.printf("Average = %.2f%n", average);
    }
} // END OF PROGRAM