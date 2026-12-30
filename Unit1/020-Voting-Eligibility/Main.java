public class Main {
    public static void main(String[] args) {
        int age = 19;
        // >= includes the boundary value 18.
        if (age >= 18) {
            System.out.println("Age " + age + ": Eligible to vote");
        } else {
            int wait = 18 - age;
            System.out.println("Age " + age + ": Not eligible. Wait " + wait + " year(s).");
        }
    }
} // END OF PROGRAM