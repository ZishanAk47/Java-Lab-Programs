public class Main {
    public static void main(String[] args) {
        int n = 19;
        int value = n;
        while (value != 1 && value != 4) {
            int sum = 0;
            int temp = value;
            while (temp > 0) {
                 int d = temp % 10;
                 sum += d * d;
                 temp /= 10;
            }
            value = sum;
        }
        if (value == 1) {
            System.out.println(n + " is a Happy number");
        } else {
            System.out.println(n + " is not a Happy number");
        }
    }
} // END OF PROGRAM