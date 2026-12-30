public class Main {
    public static void main(String[] args) {
        int year = 2024;
        // Rule: divisible by 4 but not by 100, OR divisible by 400.
        boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (leap) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
    }
} // END OF PROGRAM