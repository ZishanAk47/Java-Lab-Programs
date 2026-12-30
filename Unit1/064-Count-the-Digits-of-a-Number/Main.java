public class Main {
    public static void main(String[] args) {
        int n = 70452;
        int temp = Math.abs(n);
        int count = 0;
        do {
             temp = temp / 10; // drop the last digit
             count++;
        } while (temp > 0); // do-while runs at least once, so 0 counts as 1 digit
        System.out.println(n + " has " + count + " digit(s)");
    }
} // END OF PROGRAM