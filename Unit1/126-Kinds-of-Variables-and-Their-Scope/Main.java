public class Main {
    static int objectsMade = 0; // static variable: one copy for the whole class
    final static double GST = 0.18; // constant
    String name; // instance variable: one copy per object

     Main(String name) {
         this.name = name;
         objectsMade++;
     }

     public static void main(String[] args) {
         Main m1 = new Main("Asha");
         Main m2 = new Main("Ravi");
         System.out.println("Instance values: " + m1.name + ", " + m2.name);
         System.out.println("Static value (shared): " + objectsMade);

           int total = 500; // local variable of main
           for (int i = 1; i <= 2; i++) { // i exists only inside this loop
               int bonus = 10 * i; // local to the loop body
               total += bonus;
           }
           System.out.println("Total after loop: " + total);
           System.out.println("Price with GST: " + (1000 + 1000 * GST));
           // System.out.println(i); // error: i is out of scope here
           // GST = 0.20; // error: cannot assign a value to a final variable
    }
} // END OF PROGRAM