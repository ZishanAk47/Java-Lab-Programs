interface Payment {
    double GST = 18.0; // public static final

     double amount(); // abstract

     default double withGst() { // default method
         return round(amount() * (1 + GST / 100));
     }

     static String currency() { // static method
         return "INR";
     }

     private double round(double v) { // private helper (Java 9+)
         return Math.round(v * 100) / 100.0;
     }
}

class Ticket implements Payment {
    public double amount() {
        return 250;
    }
}

class Book implements Payment {
    public double amount() {
        return 499;
    }

     @Override
     public double withGst() { // books: no GST in this example
         return amount();
     }
}

public class Main {
    public static void main(String[] args) {
        Payment[] items = {new Ticket(), new Book()};
        for (Payment p : items) {
            String name = p.getClass().getSimpleName();
            String cur = Payment.currency();
            System.out.println(name + ": " + p.amount() + " -> " + p.withGst() + " " + cur);
        }
        System.out.println("GST constant = " + Payment.GST);
        // Payment.GST = 12; // error: cannot assign a value to final variable GST
    }
} // END OF PROGRAM