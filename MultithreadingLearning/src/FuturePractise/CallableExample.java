package FuturePractise;

import ThreadPoolPractise.ThreadPoolExecutor.CustomRejectHandler;
import ThreadPoolPractise.ThreadPoolExecutor.CustomThreadFactory;

import java.util.concurrent.*;

public class CallableExample {

    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2), new CustomThreadFactory(), new CustomRejectHandler() );


        Future<String> futureObj = executor.submit(
                () -> {;
                    try{
                        Thread.sleep(5000);
                    }catch (Exception _){

                    }
                    System.out.println("Task processed by: " + Thread.currentThread().getName());
                    return "Hello there!";
                }
        );

        System.out.println("Is done: " + futureObj.isDone());

        try{
            futureObj.get(2,TimeUnit.SECONDS);
        }catch (TimeoutException | InterruptedException | ExecutionException te){
            System.out.println("Timeout Exception happened");
        }

        try{
            futureObj.get();
        }catch (InterruptedException | ExecutionException te){
            System.out.println("Exception happened");
        }

        System.out.println("Is done: " + futureObj.isDone());
        System.out.println("Is cancelled: " + futureObj.isCancelled());

    }

}
