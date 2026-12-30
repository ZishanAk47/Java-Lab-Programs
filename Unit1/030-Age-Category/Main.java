public class Main {
    public static void main(String[] args) {
        int age = 16;
        String category;
        if (age < 0) {
            category = "Invalid age";
        } else if (age <= 12) {
            category = "Child";
        } else if (age <= 19) {
            category = "Teen";
        } else if (age <= 59) {
            category = "Adult";
        } else {
            category = "Senior";
        }
        System.out.println("Age " + age + ": " + category);
    }
} // END OF PROGRAM