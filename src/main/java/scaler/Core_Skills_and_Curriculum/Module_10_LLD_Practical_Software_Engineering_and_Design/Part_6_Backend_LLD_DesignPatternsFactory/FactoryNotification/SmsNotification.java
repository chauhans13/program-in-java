package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryNotification;

public class SmsNotification extends Notification{

    public SmsNotification(String recipient,  String message) {
        super(recipient,message);
    }


    @Override
    public void sendNotification() {
        // Logic to send an SMS
        System.out.println("SMS sent to " + getRecipient());
        System.out.println("Message: " + getMessage());
    }

    public NotificationType notificationType() {
        return NotificationType.SMS;
    }
}