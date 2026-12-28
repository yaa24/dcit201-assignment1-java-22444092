/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 4
 */

public class SmsNotification extends Notification implements Schedulable {
    private String scheduledDateTime;
    private boolean scheduled;

    public SmsNotification(String recipient, String text) {
        super(recipient, text);
        this.scheduledDateTime = null;
        this.scheduled = false;
    }

    @Override
    public boolean validateRecipient() {
        String phone = getRecipient();
        if (phone == null || phone.length() != 10 || !phone.startsWith("0")) {
            return false;
        }
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public void deliver() {
        String body = getMessage();
        String outputMsg = body;
        if (body != null && body.length() > 160) {
            outputMsg = body.substring(0, 160) + "...";
        }
        System.out.println("[SMS] To: " + getRecipient() + " | Message: " + outputMsg);
    }

    @Override
    public void schedule(String dateTime) {
        this.scheduledDateTime = dateTime;
        this.scheduled = true;
        System.out.println("SMS scheduled for " + dateTime + " to " + getRecipient());
    }

    @Override
    public void cancel() {
        this.scheduledDateTime = null;
        this.scheduled = false;
        System.out.println("SMS schedule cancelled for " + getRecipient());
    }

    @Override
    public boolean isScheduled() {
        return scheduled;
    }
}
