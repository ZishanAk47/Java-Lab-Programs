public class Main {
    public static void main(String[] args) {
        String storedUser = "admin";
        String storedPass = "java@123";
        String user = "admin";
        String pass = "java@123";
        // equals() compares the characters; == compares object references.
        if (user.equals(storedUser) && pass.equals(storedPass)) {
            System.out.println("Login successful. Welcome " + user + "!");
        } else if (!user.equals(storedUser)) {
            System.out.println("Unknown username");
        } else {
            System.out.println("Wrong password");
        }
    }
} // END OF PROGRAM