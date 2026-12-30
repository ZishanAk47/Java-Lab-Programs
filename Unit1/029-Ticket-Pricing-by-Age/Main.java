public class Main {
    public static void main(String[] args) {
        int age = 65;
        int price;
        if (age < 12) {
            price = 100; // child rate
        } else if (age >= 60) {
            price = 120; // senior rate
        } else {
            price = 200; // adult rate
        }
        System.out.println("Age " + age + " -> Ticket price Rs " + price);
    }
} // END OF PROGRAM