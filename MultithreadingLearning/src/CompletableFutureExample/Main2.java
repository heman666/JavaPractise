package CompletableFutureExample;

import ThreadPoolPractise.ThreadPoolExecutor.CustomRejectHandler;
import ThreadPoolPractise.ThreadPoolExecutor.CustomThreadFactory;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main2 {
    public static void main(String[] args) {

        try {
            ThreadPoolExecutor executor = new ThreadPoolExecutor(1, 1, 1, TimeUnit.HOURS,
                    new ArrayBlockingQueue<>(2), new CustomThreadFactory(), new CustomRejectHandler());

            CompletableFuture<String> asyncTask1 = CompletableFuture.supplyAsync(() -> {
                try{
                    Thread.sleep(5000);
                }catch (Exception e){

                }
                return "task completed";
            }, executor).thenApply((String val) -> {
                return val + " Hello from the callback function";
            });

        }catch (Exception e){

        }

        System.out.println("Printing from the main thread");
    }
}
