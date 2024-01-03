package java8.realtime;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class EvenAndOldPrintByES {

    static ExecutorService executorService = Executors.newFixedThreadPool(2);
    public static void main(String[] args) {
        IntStream.rangeClosed(1,10)
                .forEach(num->{
                     CompletableFuture<Integer> oldCompletableFuture = CompletableFuture.completedFuture(num)
                            .thenApplyAsync(x -> {
                                if (x % 2 != 0) {
                                    System.out.println("Thread Name=" + Thread.currentThread().getName() + " Value=" + x);
                                }
                                return num;
                            }, executorService);
                    oldCompletableFuture.join();

                    CompletableFuture<Integer> evenCompletableFuture = CompletableFuture.completedFuture(num)
                            .thenApplyAsync(x -> {
                                if (x % 2 == 0) {
                                    System.out.println("Thread Name=" + Thread.currentThread().getName() + " Value=" + x);
                                }
                                return num;
                            }, executorService);
                    evenCompletableFuture.join();
                });
        executorService.shutdown();
    }
}
