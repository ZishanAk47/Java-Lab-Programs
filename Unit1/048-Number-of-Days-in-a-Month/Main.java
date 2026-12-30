public class Main {
    public static void main(String[] args) {
        int month = 2;
        int year = 2024;
        int days;
        switch (month) {
            case 4: case 6: case 9: case 11:
                 days = 30; break;
            case 2:
                 boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
                 days = leap ? 29 : 28; break;
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                 days = 31; break;
            default:
                 days = -1;
        }
        if (days == -1) {
            System.out.println("Invalid month");
        } else {
            System.out.println("Month " + month + " of " + year + " has " + days + " days");
        }
    }
} // END OF PROGRAM