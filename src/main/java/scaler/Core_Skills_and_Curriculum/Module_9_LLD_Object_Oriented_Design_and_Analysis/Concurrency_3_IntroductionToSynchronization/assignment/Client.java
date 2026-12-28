package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.Concurrency_3_IntroductionToSynchronization.assignment;

public class Client {
    public static void main(String[] args) {

        Counter counter = new Counter(0);
        //Increment Thread

        Thread incThread = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                counter.incValue(i);
            }
        });
        // Decrement Thread
        Thread decThread = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                counter.decValue(i);
            }
        });

        //Start the Thread
        incThread.start();
        decThread.start();
        // Wait for both thread to finsh
        try {
            incThread.join();
            decThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        // Final value should be 0 if synchronization works
        System.out.println("Final Counter Value: " + counter.getValue());
    }
}
