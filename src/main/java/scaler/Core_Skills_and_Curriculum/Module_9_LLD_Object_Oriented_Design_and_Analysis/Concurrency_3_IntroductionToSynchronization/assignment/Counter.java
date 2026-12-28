package scaler.Core_Skills_and_Curriculum.Module_9_LLD_Object_Oriented_Design_and_Analysis.Concurrency_3_IntroductionToSynchronization.assignment;



public class Counter {

    private int count = 0;

    public Counter(int count) {
        this.count = count;
    }

    synchronized public void incValue(int offset) {
        this.count += offset;
    }

    synchronized public int getValue() {
        return this.count;
    }

    synchronized public void decValue(int offset) {
        this.count -= offset;
    }

}