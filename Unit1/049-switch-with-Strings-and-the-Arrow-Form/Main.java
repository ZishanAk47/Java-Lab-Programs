public class Main {
    public static void main(String[] args) {
        String day = "SAT";
        switch (day) { // classic switch on a String
            case "SAT":
            case "SUN":
                System.out.println(day + " is a weekend day");
                break;
            default:
                System.out.println(day + " is a working day");
        }

           int month = 4;
           String season = switch (month) { // switch expression with arrows
               case 12, 1, 2 -> "Winter";
               case 3, 4, 5 -> "Summer";
               case 6, 7, 8, 9 -> "Monsoon";
               case 10, 11 -> "Post-monsoon";
               default -> "Invalid month";
           };
           System.out.println("Month " + month + ": " + season);
    }
} // END OF PROGRAM