class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("To: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {
        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int limit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = limit;
    }

    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message,
             s.phoneNumber, s.characterLimit);
    }

    void send() {
        System.out.println("\nSMS NOTIFICATION");
        System.out.println("Phone: " + phoneNumber);

        String sms = message;

        if (sms.length() > characterLimit) {
            sms = sms.substring(0, characterLimit);
        }

        System.out.println("Message: " + sms);
    }
}

class PushNotification extends Notification {
    String deviceID;
    int priority;

    PushNotification(String recipient, String message,
                     String deviceID, int priority) {
        super(recipient, message);
        this.deviceID = deviceID;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        this(p.recipient, p.message,
             p.deviceID, p.priority);
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceID);
        System.out.println("Priority: " + priority);
    }
}

public class NotificationService {
    public static void main(String[] args) {

        EmailNotification email = new EmailNotification(
            "Ravi", "Your order is confirmed",
            "Order Update", true
        );

        SMSNotification sms = new SMSNotification(
            "Ravi", "Your order is confirmed",
            "9876543210", 15
        );

        PushNotification push = new PushNotification(
            "Ravi", "Your order is confirmed",
            "DEVICE101", 1
        );

        // Resending as copies keeps channel details.
        EmailNotification emailCopy =
            new EmailNotification(email);

        SMSNotification smsCopy =
            new SMSNotification(sms);

        PushNotification pushCopy =
            new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}