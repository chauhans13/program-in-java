package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_4_Backend_LLD_DesignPatternsBuilder.BuilderMessage;

import java.util.concurrent.TimeUnit;

public class MessageBuilderTest {
    public static void main(String[] args) {
        // Test a text message
        /*Message textMessage = new MessageBuilder()
                .messageType(MessageType.TEXT)
                .content("Hello, this is a text message")
                .sender("Alice")
                .recipient("Bob")
                .isDelivered(true)
                .build();

        System.out.println("Text Message: " + textMessage.getContent());
        System.out.println("Delivered: " + textMessage.isDelivered());
        System.out.println("Timestamp: " + textMessage.getTimestamp());

        // Test an image message
        Message imageMessage = new MessageBuilder()
                .messageType(MessageType.IMAGE)
                .content("image.png")
                .sender("Charlie")
                .recipient("Dave")
                .isDelivered(false)
                .timestamp(System.currentTimeMillis())
                .build();

        System.out.println("\nImage Message: " + imageMessage.getContent());
        System.out.println("Delivered: " + imageMessage.isDelivered());
        System.out.println("Timestamp: " + imageMessage.getTimestamp());

        // Test a message without sender (should throw an exception)
        try {
            new MessageBuilder()
                    .messageType(MessageType.VIDEO)
                    .content("video.mp4")
                    .recipient("Eve")
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("\nExpected Error: " + e.getMessage());
        }

        // Test a message without recipient (should throw an exception)
        try {
            new MessageBuilder()
                    .messageType(MessageType.AUDIO)
                    .content("audio.mp3")
                    .sender("Frank")
                    .build();
        } catch (IllegalStateException e) {
            System.out.println("\nExpected Error: " + e.getMessage());
        }*/

       /* Message msg = Message.builder()
                .messageType(MessageType.TEXT)
                .content("Hello, World!")
                .sender("Alice")
                .recipient("Bob")
                .isDelivered(true)
                .build();*/
    }
}
