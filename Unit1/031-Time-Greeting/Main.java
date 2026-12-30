public class Main {
    public static void main(String[] args) {
        int hour = 14;
        if (hour < 0 || hour > 23) {
            System.out.println("Invalid hour");
        } else if (hour >= 5 && hour <= 11) {
            System.out.println("Good Morning");
        } else if (hour >= 12 && hour <= 16) {
            System.out.println("Good Afternoon");
        } else if (hour >= 17 && hour <= 20) {
            System.out.println("Good Evening");
        } else {
            System.out.println("Good Night");
        }
    }
} // END OF PROGRAM