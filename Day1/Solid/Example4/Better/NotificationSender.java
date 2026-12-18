import java.util.List;

public class NotificationSender {
    
    /**
     * We can modifiy this class whenever notification introduced 
     * and This Violates Open Close Principle 
     */

    public void sendNotifications(List<String> notificationTypes, String message) {
        for (NotificationType notificationType : notificationTypes) {
            switch (notificationType) {
                case "SMS":
                    sendSMSNotification notification = new sendSMSNotification();
                    notification.sendSMSNotifications(message);
                    break;
                case "EMAIL":
                    EmailNotification notification = new EmailNotification();
                    notification.sendEmailNotification(message);
                    break;
                case "PUSH":
                    sendPushNotification notification = new sendPushNotification();
                    notification.sendPushNotifications(message);
                    break;
            }
        }
    }
}