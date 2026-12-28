/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 4
 */

public class EmailNotification extends Notification implements Schedulable {
    private String subject;
    private String scheduledDateTime;
    private boolean scheduled;

    public EmailNotification(String recipient, String subject, String text) {
        super(recipient, text);
        this.subject = subject;
        this.scheduledDateTime = null;
        this.scheduled = false;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public boolean validateRecipient() {
        String email = getRecipient();
        if (email == null) {
            return false;
        }
        int atIndex = email.indexOf('@');
        int dotIndex = email.lastIndexOf('.');
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1;
    }

    @Override
    public void deliver() {
        System.out.println("[EMAIL] To: " + getRecipient() + " | Subject: " + subject + " | Body: " + getMessage());
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledDateTime = dateTime;
        this.scheduled = true;
        System.out.println("Email scheduled for " + dateTime + " to " + getRecipient());
    }

    @Override
    public void cancel() {
        this.scheduledDateTime = null;
        this.scheduled = false;
        System.out.println("Email schedule cancelled for " + getRecipient());
    }

    @Override
    public boolean isScheduled() {
        return scheduled;
    }
}
