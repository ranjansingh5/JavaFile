// Custom Exception
class InvalidNotificationException extends Exception {
    public InvalidNotificationException(String message) {
        super(message);
    }
}

// Abstract Class
abstract class Notification {
    private String recipient;
    private String message;

    public Notification(String recipient, String message) throws InvalidNotificationException {
        if (recipient == null || recipient.trim().isEmpty()) {
            throw new InvalidNotificationException("Recipient cannot be empty.");
        }
        if (message == null || message.trim().isEmpty()) {
            throw new InvalidNotificationException("Message cannot be empty.");
        }
        this.recipient = recipient;
        this.message = message;
    }

    // Encapsulation
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    // Abstract method
    public abstract void send();
}

// Subclass: Email Notification
class EmailNotification extends Notification {
    private String subject;

    public EmailNotification(String recipient, String message, String subject)
            throws InvalidNotificationException {
        super(recipient, message);
        if (subject == null || subject.trim().isEmpty()) {
            throw new InvalidNotificationException("Email subject cannot be empty.");
        }
        this.subject = subject;
    }

    @Override
    public void send() {
        System.out.println("Sending EMAIL to " + getRecipient() +
                " | Subject: " + subject +
                " | Message: " + getMessage());
    }
}

// Subclass: SMS Notification
class SMSNotification extends Notification {
    public SMSNotification(String recipient, String message)
            throws InvalidNotificationException {
        super(recipient, message);
        if (!recipient.matches("\\d{10}")) {
            throw new InvalidNotificationException("Invalid phone number for
