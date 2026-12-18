public class sendPushNotification implements Notification {
    @Override
    public void sendMessage(String message) {
        System.out.println("Push: " + message);
    }
}
