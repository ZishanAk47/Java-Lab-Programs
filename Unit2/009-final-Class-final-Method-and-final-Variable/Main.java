class Bank {
    static final double MIN_BALANCE = 1000.0; // constant
    final String ifsc; // blank final: assigned once in the constructor

     Bank(String ifsc) {
         this.ifsc = ifsc;
     }

     final void rules() { // cannot be overridden
         System.out.println("Minimum balance is " + MIN_BALANCE);
     }
}

class Branch extends Bank {
    Branch() {
        super("LIET0001");
    }
    // void rules() { } // error: rules() in Branch cannot override rules() in Bank
}

final class Utility { // cannot be extended
    static int square(int x) {
        return x * x;
    }
}

// class MyUtility extends Utility { } // error: cannot inherit from final Utility

public class Main {
    public static void main(String[] args) {
        Branch b = new Branch();
        b.rules(); // VALID: a final method is inherited and can be called
        System.out.println("IFSC = " + b.ifsc); // VALID: reading a final field
        System.out.println("square(9) = " + Utility.square(9)); // VALID: final class use
        final int LIMIT = 5; // final local variable
        System.out.println("LIMIT = " + LIMIT);
        // LIMIT = 6; // error: cannot assign a value to final variable LIMIT
        // Bank.MIN_BALANCE = 5; // error: cannot assign a value to final variable
        // b.ifsc = "X"; // error: cannot assign a value to final variable ifsc
    }
} // END OF PROGRAM