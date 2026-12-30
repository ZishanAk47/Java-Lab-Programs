class Ticket {
    static int count = 0; // shared by all Ticket objects
    int id; // each ticket has its own id

    Ticket() {
        count++;
        id = 1000 + count;
    }
}

public class Main {
    public static void main(String[] args) {
        Ticket t1 = new Ticket();
        Ticket t2 = new Ticket();
        Ticket t3 = new Ticket();
        System.out.println("IDs: " + t1.id + ", " + t2.id + ", " + t3.id);
        // a static variable is accessed with the class name
        System.out.println("Tickets created: " + Ticket.count);
    }
} // END OF PROGRAM