/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 4
 */

public class PushNotification extends Notification {
    private String appName;

    public PushNotification(String recipient, String appName, String text) {
        super(recipient, text);
        this.appName = appName;
    }

    public String getAppName() {
        return appName;
    }

    @Override
    public boolean validateRecipient() {
        String target = getRecipient();
        return target != null && !target.trim().isEmpty();
    }

    @Override
    public void deliver() {
        System.out.println("[PUSH: " + appName + "] To: " + getRecipient() + " | Alert: " + getMessage());
    }
}
