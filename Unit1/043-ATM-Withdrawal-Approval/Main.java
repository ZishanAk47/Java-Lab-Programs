public class Main {
    public static void main(String[] args) {
        double balance = 15000;
        int amount = 4500;
        int dailyLimit = 20000;
        if (amount <= 0 || amount % 100 != 0) {
            System.out.println("Rejected: amount must be a positive multiple of 100");
        } else if (amount > dailyLimit) {
            System.out.println("Rejected: daily limit is Rs " + dailyLimit);
        } else if (amount > balance) {
            System.out.println("Rejected: insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Approved. Collect Rs " + amount + ". Balance: Rs " + balance);
        }
    }
} // END OF PROGRAM