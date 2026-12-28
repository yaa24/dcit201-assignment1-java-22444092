/**
 * Name: NANA YAA BOADIWAA ATAKORA
 * ID: 22444092
 * Question 4
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications;

    public NotificationService() {
        this.notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public void sendAll() {
        for (Notification ntf : notifications) {
            ntf.send();
        }
    }

    public void scheduleAll(String scheduledTime) {
        for (Notification n : notifications) {
            if (n instanceof Schedulable s) {
                s.schedule(scheduledTime);
            }
        }
    }
}
