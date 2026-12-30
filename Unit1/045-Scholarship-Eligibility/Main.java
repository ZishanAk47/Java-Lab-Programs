public class Main {
    public static void main(String[] args) {
        int marks = 88;
        double income = 250000;
        boolean meritCum = marks >= 85 && income <= 300000;
        boolean topMerit = marks >= 95;
        if (meritCum || topMerit) {
            System.out.println("Eligible for scholarship");
        } else {
            System.out.println("Not eligible for scholarship");
        }
    }
} // END OF PROGRAM