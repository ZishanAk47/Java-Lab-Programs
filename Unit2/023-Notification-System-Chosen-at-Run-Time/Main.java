interface Notification {
    void notifyUser(String user, String text);

     default String channelInfo() { // default method (Java 8+)
         return getClass().getSimpleName();
     }
}

class EmailNotification implements Notification {
    public void notifyUser(String user, String text) {
        System.out.println("Email to " + user + "@college.edu: " + text);
    }
}

class SMSNotification implements Notification {
    public void notifyUser(String user, String text) {
        System.out.println("SMS to " + user + ": " + text);
    }
}

class PushNotification implements Notification {
    public void notifyUser(String user, String text) {
        System.out.println("Push to " + user + "'s phone: " + text);
    }
}

public class Main {
    static Notification create(String type) { // simple factory
        switch (type) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            default:
                return new PushNotification();
        }
    }

    public static void main(String[] args) {
        String[][] users = {{"ravi", "email"}, {"meera", "sms"}, {"john", "push"}};
        for (String[] u : users) {
            Notification n = create(u[1]);
            System.out.print("(" + n.channelInfo() + ") ");
            n.notifyUser(u[0], "Exam timetable published");
        }
    }
} // END OF PROGRAM