public class Main {
    public static void main(String[] args) {
        double cost = 500;
        double selling = 650;
        if (selling > cost) {
            double profit = selling - cost;
            System.out.printf("Profit of Rs %.2f (%.1f%%)%n", profit, profit * 100 / cost);
        } else if (selling < cost) {
            double loss = cost - selling;
            System.out.printf("Loss of Rs %.2f (%.1f%%)%n", loss, loss * 100 / cost);
        } else {
            System.out.println("No Profit No Loss");
        }
    }
} // END OF PROGRAM