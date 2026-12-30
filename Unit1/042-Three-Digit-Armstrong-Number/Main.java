public class Main {
    public static void main(String[] args) {
        int n = 153;
        int hundreds = n / 100;
        int tens = (n / 10) % 10;
        int units = n % 10;
        int sum = hundreds * hundreds * hundreds + tens * tens * tens + units * units * units;
        if (n >= 100 && n <= 999 && sum == n) {
            System.out.println(n + " is an Armstrong number");
        } else {
            System.out.println(n + " is not Armstrong (sum of cubes = " + sum + ")");
        }
    }
} // END OF PROGRAM