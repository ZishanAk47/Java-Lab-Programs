class InsufficientBalanceException extends Exception { // checked
    private final double shortBy;

     InsufficientBalanceException(String msg, double shortBy) {
         super(msg);
         this.shortBy = shortBy;
     }

     double getShortBy() {
         return shortBy;
     }
}

class InvalidAgeException extends RuntimeException { // unchecked
    InvalidAgeException(String msg) {
        super(msg);
    }
}

class Account {
    double balance = 5000;

     void withdraw(double amt) throws InsufficientBalanceException {
         if (amt > balance) {
             throw new InsufficientBalanceException("Cannot withdraw " + amt, amt - balance);
         }
         balance -= amt;
         System.out.println("Withdrawn " + amt + ", balance " + balance);
     }

     static void openAccount(String name, int age) {
         if (age < 18) throw new InvalidAgeException(name + " is " + age
                 + "; minimum age is 18");
         System.out.println("Account opened for " + name);
     }
}

public class Main {
    public static void main(String[] args) {
        Account acc = new Account();
        try {
            acc.withdraw(2000);
            acc.withdraw(4000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage() + " (short by " + e.getShortBy() + ")");
        }
        try {
            Account.openAccount("Asha", 21);
            Account.openAccount("Ravi", 16);
        } catch (InvalidAgeException e) {
            System.out.println("InvalidAgeException: " + e.getMessage());
        }
    }
} // END OF PROGRAM