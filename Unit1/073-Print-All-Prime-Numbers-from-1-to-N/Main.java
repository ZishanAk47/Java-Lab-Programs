public class Main {
    public static void main(String[] args) {
        int n = 50;
        for (int num = 2; num <= n; num++) {
            boolean prime = true;
            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }
} // END OF PROGRAM