import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RunThreads {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        executorService.execute(() -> runJob("Job 1"));
        executorService.execute(() -> runJob("Job 2"));
        System.out.println("Reached main thread" + Thread.getAllStackTraces());
        executorService.shutdown();
    }

    private static void runJob(String jobName){
        for(int i = 0; i< 25; i++){
            String threadName = Thread.currentThread().getName();
            System.out.println(jobName + " is running on " + threadName + " on " + Integer.toString(i) + " iteration");
        }
    }
}
