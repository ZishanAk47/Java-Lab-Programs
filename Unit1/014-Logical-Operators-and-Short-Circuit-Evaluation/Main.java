public class Main {
    static boolean check(String label, boolean value) {
        System.out.println("-> evaluating " + label);
        return value;
    }

    public static void main(String[] args) {
        System.out.println("false && ... :");
        boolean r1 = check("A", false) && check("B", true); // B is skipped
        System.out.println("result = " + r1);

         System.out.println("true || ... :");
         boolean r2 = check("A", true) || check("B", false); // B is skipped
         System.out.println("result = " + r2);

         int den = 0;
         if (den != 0 && 10 / den > 1) { // safe: division never happens when den is 0
             System.out.println("big");
         } else {
             System.out.println("Division skipped safely");
         }
         int marks = 72;
         String result = (marks >= 40) ? "Pass" : "Fail"; // ternary operator
         System.out.println("Ternary: " + result);
    }
} // END OF PROGRAM