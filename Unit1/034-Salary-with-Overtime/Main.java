public class Main {
    public static void main(String[] args) {
        int hours = 46;
        double rate = 200;
        double pay;
        if (hours <= 40) {
            pay = hours * rate;
        } else {
            int overtime = hours - 40;
            pay = 40 * rate + overtime * rate * 1.5;
        }
        System.out.printf("Hours = %d, Salary = Rs %.2f%n", hours, pay);
    }
} // END OF PROGRAM