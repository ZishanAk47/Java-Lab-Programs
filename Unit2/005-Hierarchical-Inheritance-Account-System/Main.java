 class Account {
     String accNo;
     double balance;

      Account(String accNo, double balance) {
          this.accNo = accNo;
          this.balance = balance;
      }

      void deposit(double amt) {
          balance += amt;
          System.out.println(accNo + ": deposited " + amt);
      }

      void show() {
          System.out.println(accNo + ": balance = " + balance);
      }
 }

 class SavingsAccount extends Account {








     double rate = 4.0;

     SavingsAccount(String no, double bal) {
         super(no, bal);
     }

     void addInterest() {
         double interest = balance * rate / 100;
         balance += interest;
         System.out.println(accNo + ": interest added " + interest);
     }
}

class CurrentAccount extends Account {
    double overdraft = 5000;

     CurrentAccount(String no, double bal) {
         super(no, bal);
     }

     void withdraw(double amt) {
         if (amt <= balance + overdraft) {
             balance -= amt;
             System.out.println(accNo + ": withdrew " + amt);
         } else {
             System.out.println(accNo + ": withdrawal of " + amt + " refused");
         }
     }
}

public class Main {
    public static void main(String[] args) {
        SavingsAccount s = new SavingsAccount("SB-01", 10000);
        s.deposit(2000); // inherited
        s.addInterest(); // own method
        s.show(); // inherited

          CurrentAccount c = new CurrentAccount("CA-07", 3000);
          c.withdraw(7000); // uses overdraft
          c.withdraw(5000); // exceeds the limit
          c.show();
    }
} // END OF PROGRAM