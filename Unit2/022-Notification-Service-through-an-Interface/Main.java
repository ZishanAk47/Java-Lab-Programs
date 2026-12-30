interface Notifier {
    void send(String to, String message);
}

class EmailNotifier implements Notifier {
    public void send(String to, String message) {
        System.out.println("[EMAIL to " + to + "] " + message);
    }
}

class SmsNotifier implements Notifier {
    public void send(String to, String message) {
        String shortMsg = message;
        if (message.length() > 20) {
            shortMsg = message.substring(0, 20) + "...";
        }
        System.out.println("[SMS to " + to + "] " + shortMsg);
    }
}

class WhatsAppNotifier implements Notifier {
    public void send(String to, String message) {
        System.out.println("[WHATSAPP to " + to + "] " + message + " :)");
    }
}

class NotificationService {
    private Notifier notifier; // depends on the interface, not on a class

     NotificationService(Notifier notifier) {
         this.notifier = notifier;
     }

     void alertFeeDue(String student) {
         notifier.send(student, "Your semester fee is due on 15th.");
     }
}

public class Main {
    public static void main(String[] args) {
        Notifier[] channels = {
            new EmailNotifier(), new SmsNotifier(), new WhatsAppNotifier()
        };
        for (Notifier n : channels) {
            new NotificationService(n).alertFeeDue("Asha");
        }
    }
} // END OF PROGRAM