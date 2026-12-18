import java.util.List;

public class NotificationSender {
    
    /**
     * This class has no need of modification
     * because it will not depend on Type of Notification
     * Instead of being tightly coupled to type of notification , we now depend on notificatiion interface 
     * Even if we introduce new type of notification or remove any older one , the sender class is not impacted 
     */

    public void sendNotifications(List<Notification> notification, String message) {
        for (Notification notification : notification) {
            notification.sendMessage(message);
        }
    }
}