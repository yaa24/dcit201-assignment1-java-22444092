/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 4
 */


public abstract class Notification {
    
    private String recipient;
    private String message;
    private boolean sent;

   
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
        this.sent = false;
    }

    
    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSent() {
        return sent;
    }

   
    public abstract boolean validateRecipient();
    public abstract void deliver();

    
    public final void send() {
        if (!validateRecipient()) {
            // CUSTOMIZE: You can reword the invalid recipient console message
            System.out.println("Failed to send: Invalid recipient (" + recipient + ")");
            return;
        }
        deliver();
        sent = true;
    }
}
