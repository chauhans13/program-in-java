package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryNotification;

public class NotificationFactory {

    public static Notification createNotification(NotificationType notificationType, String recipient, String message, String sender){
        return switch (notificationType){
            case SMS -> new SmsNotification(recipient,message);
            case PUSH -> new PushNotification(recipient,message);
            case EMAIL -> new EmailNotification(recipient,sender,message);
            default -> throw new IllegalArgumentException("Invalid notification type");
        };
    }
}