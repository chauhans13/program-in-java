package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_6_Backend_LLD_DesignPatternsFactory.FactoryNotification;

public abstract class Notification {
    private String recipient;
    private String message;
    public abstract NotificationType notificationType();
    public abstract void sendNotification();
    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }
    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

}