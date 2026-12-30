public class Main {
    public static void main(String[] args) {
        String name = "Asha";
        int marks = 87;
        double percent = 87.5;

          // print: no new line afterwards, so the next text continues here.
          System.out.print("Java ");
          System.out.print("Programming");
          // println: prints, then moves to the next line.
          System.out.println(" - Unit I");
          // printf: %s = text, %d = whole number, %.1f = 1 decimal, %n = new line.
          System.out.printf("Name: %s, Marks: %d, Percent: %.1f%n", name, marks, percent);
    }
} // END OF PROGRAM