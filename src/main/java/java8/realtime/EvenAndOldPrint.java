package java8.realtime;


import java.util.concurrent.CompletableFuture;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

public class EvenAndOldPrint {

    public static  Object object = new Object();
    public static IntPredicate evenPredicate = x->x%2==0;
    public static IntPredicate oldPredicate = x->x%2!=0;
    public static void main(String[] args) throws InterruptedException {

        System.out.println(String.join("-", "PRODUCT_SPECS", "RFSS", 1 + "-" + "ruleset"));
        CompletableFuture.runAsync(()->EvenAndOldPrint.printResult(evenPredicate));
        CompletableFuture.runAsync(()->EvenAndOldPrint.printResult(oldPredicate));
        Thread.sleep(1000);
    }

    public static void printResult(IntPredicate condition){
        IntStream.rangeClosed(1,10)
                .filter(condition)
                .forEach(EvenAndOldPrint :: execute);
    }
    public static void execute(int num){
        synchronized (object){
            try {
            System.out.println("Thread name="+Thread.currentThread().getName()+" Value="+num);
            object.notify();
            object.wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
