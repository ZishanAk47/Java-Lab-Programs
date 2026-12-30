public class Main {
    public static void main(String[] args) {
        // Principal: the money deposited.
        double principal = 10000;
        // Rate of interest per year, in percent.
        double rate = 5;
        // Time in years.
        double time = 2;

          // Multiply first, then divide by 100.
          double interest = (principal * rate * time) / 100;
          // Total money after interest is added.
          double amount = principal + interest;

          System.out.println("Simple Interest = " + interest);
          System.out.println("Total Amount = " + amount);
    }
} // END OF PROGRAM