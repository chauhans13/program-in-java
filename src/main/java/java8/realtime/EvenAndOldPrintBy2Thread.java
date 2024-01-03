package java8.realtime;

public class EvenAndOldPrintBy2Thread implements Runnable{

    static  int count=1;

    public EvenAndOldPrintBy2Thread(Object object) {
        this.object = object;
    }

    Object object;

    @Override
    public void run() {

        while (count<=10){
            if(count%2==0 && Thread.currentThread().getName().equals("even")){
                synchronized (object) {
                    System.out.println("Thread Name=" + Thread.currentThread().getName() + " Value=" + count);
                count ++;
                    try {
                        object.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            if(count%2!=0 && Thread.currentThread().getName().equals("old")){
                synchronized (object) {
                    System.out.println("Thread Name=" + Thread.currentThread().getName() + " Value=" + count);
                    count ++;
                    object.notify();

                }
            }
        }
    }

    public static void main(String[] args) {
        Object lock = new Object();

        Runnable r1 = new EvenAndOldPrintBy2Thread(lock);
        Runnable r2 = new EvenAndOldPrintBy2Thread(lock);
        new Thread(r1,"even").start();
        new Thread(r2,"old").start();
    }
}
