/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 4
 */

public class NotificationTest {
    public static void main(String[] args) {

        NotificationService notifier = new NotificationService();

        Notification sms1 = new SmsNotification("0249977643", "Your DCIT 201 grade has been posted on Sakai.");
        Notification email1 = new EmailNotification("nanayaa@st.ug.edu.gh", "Assignment Receipt", "Your Assignment 2 submission was received.");
        Notification push1 = new PushNotification("device-token-7801", "UG Mobile", "Reminder: Online class starts in 18 minutes.");

        Notification badEmail = new EmailNotification("nanaboadiwaa.com", "Test", "This should fail validation.");

        String longText = "Dear Student, please ensure that your DCIT 201 Assignment 1 is complete and that all Java files compile successfully without package statements. Remember to upload and push your final work to your public GitHub repository before the submission deadline.";
        Notification longSms = new SmsNotification("0501234567", longText);

        notifier.add(sms1);
        notifier.add(email1);
        notifier.add(push1);
        notifier.add(badEmail);
        notifier.add(longSms);

        System.out.println("=== 1. Scheduling Notifications ===");
        notifier.scheduleAll("2026-12-30 10:00 AM");

        System.out.println("\n=== 2. Sending All Notifications ===");
        notifier.sendAll();

        System.out.println("\n=== 3. Delivery & Schedule Status Check ===");
        System.out.println("SMS 1 sent? " + sms1.isSent() + " | Scheduled? " + ((Schedulable) sms1).isScheduled());
        System.out.println("Email 1 sent? " + email1.isSent() + " | Scheduled? " + ((Schedulable) email1).isScheduled());
        System.out.println("Push 1 sent? " + push1.isSent() + " (Not Schedulable)");
        System.out.println("Bad Email sent? " + badEmail.isSent());
        System.out.println("Long SMS sent? " + longSms.isSent());
    }
}
