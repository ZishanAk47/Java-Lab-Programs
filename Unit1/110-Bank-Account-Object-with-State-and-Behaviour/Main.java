class Account {
    String holder;
    double balance;

     void deposit(double amount) {
         if (amount <= 0) {
             System.out.println("Invalid deposit");
             return;
         }
         balance += amount;
         System.out.println("Deposited " + amount + ", balance = " + balance);
     }

     void withdraw(double amount) {
         if (amount > balance) {
             System.out.println("Insufficient balance for " + amount);
         } else {
             balance -= amount;
             System.out.println("Withdrew " + amount + ", balance = " + balance);
         }
     }
}

public class Main {
    public static void main(String[] args) {
        Account acc = new Account();
        acc.holder = "Meena";
        acc.deposit(5000);
        acc.withdraw(1200);
        acc.withdraw(10000);
        acc.deposit(-50);
        System.out.println(acc.holder + " final balance = " + acc.balance);
    }
} // END OF PROGRAM