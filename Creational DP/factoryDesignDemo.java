// Step 1: Create an interface
interface Notification {
    void notifyUser();
}

// Step 2: Create concrete classes implementing the interface
class SMSNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an SMS Notification...");
    }
}

class EmailNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending an Email Notification...");
    }
}

class PushNotification implements Notification {
    @Override
    public void notifyUser() {
        System.out.println("Sending a Push Notification...");
    }
}

// Step 3: Create the Factory class
class NotificationFactory {

    public Notification createNotification(String channel) {
        if (channel == null || channel.isEmpty()) {
            return null;
        }

        // Using equalsIgnoreCase for safe string comparison
        if (channel.equalsIgnoreCase("SMS")) {
            return new SMSNotification();
        } else if (channel.equalsIgnoreCase("EMAIL")) {
            return new EmailNotification();
        } else if (channel.equalsIgnoreCase("PUSH")) {
            return new PushNotification();
        }

        System.out.println("Unknown notification channel: " + channel);
        return null;
    }
}

// Step 4: Use the Factory in main program
public class factoryDesignDemo {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();

        // Create and use different notifications
        Notification n1 = factory.createNotification("Email");
        if (n1 != null) n1.notifyUser();

        Notification n2 = factory.createNotification("sms");
        if (n2 != null) n2.notifyUser();

        Notification n3 = factory.createNotification("PUSH");
        if (n3 != null) n3.notifyUser();

        // Try an invalid type
        Notification n4 = factory.createNotification("fax");
        if (n4 != null) n4.notifyUser();
    }
}
