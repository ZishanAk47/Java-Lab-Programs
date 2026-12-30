class Library {
    public String name = "City Library";
    protected int books = 1200;
    int members = 300; // default (package-private)
    private String password = "secret";

     private boolean checkPassword(String p) {
         return password.equals(p);
     }

     public boolean login(String p) { // public method uses the private one
         return checkPassword(p);
     }
}

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        System.out.println("public: " + lib.name);
        System.out.println("protected: " + lib.books + " (same package)");
        System.out.println("default: " + lib.members + " (same package)");
        // System.out.println(lib.password); // error: password has private access
        System.out.println("private, via a public method: " + lib.login("secret"));
    }
} // END OF PROGRAM