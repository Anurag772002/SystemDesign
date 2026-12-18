public class sendSMSNotification implements Notification {
    @Override
    public void sendMessage(String message) {
        System.out.println("SMS: " + message);
    }
}
