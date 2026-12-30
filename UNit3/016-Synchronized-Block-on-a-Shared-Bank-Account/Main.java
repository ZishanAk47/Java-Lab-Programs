class Account {
    private int balance = 1000;

     void deposit(int amt) {
         synchronized (this) { // critical section
             balance += amt;
         }
     }

     void withdraw(int amt) {
         synchronized (this) {
             if (balance >= amt) balance -= amt;
         }
     }

     int getBalance() {
         synchronized (this) {
             return balance;
         }
     }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Account acc = new Account();
        Thread[] ts = new Thread[4];
        for (int i = 0; i < ts.length; i++) {
            ts[i] = new Thread(() -> {
                for (int k = 0; k < 1000; k++) {
                    acc.deposit(10);
                    acc.withdraw(5);
                }
            });
            ts[i].start();
        }
        for (Thread t : ts) t.join();
        System.out.println("Final balance = " + acc.getBalance() + " (expected 21000)");
    }
} // END OF PROGRAM