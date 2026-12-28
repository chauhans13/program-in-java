package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryNotification;

public class PushNotification extends Notification{
    public PushNotification(String recipient, String message) {
        super(recipient,message);
    }

    @Override
    public void sendNotification() {
        // Logic to send a push notification
        System.out.println("Push notification sent to device " + getRecipient());
        System.out.println("Message: " + getMessage());
    }

    public NotificationType notificationType() {
        return NotificationType.PUSH;
    }
}