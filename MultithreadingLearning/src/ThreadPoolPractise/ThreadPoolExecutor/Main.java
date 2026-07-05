package ThreadPoolPractise.ThreadPoolExecutor;


import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(2, 4, 6, TimeUnit.SECONDS,
                                                           new ArrayBlockingQueue<>(2), new CustomThreadFactory(), new CustomRejectHandler() );


        for(int i=1;i<=10;i++){
            executor.submit(
                    () -> {;
                        try{
                            Thread.sleep(5000);
                        }catch (Exception _){

                        }
                        System.out.println("Task processed by: " + Thread.currentThread().getName());
                    }
            );
        }


    }
}
