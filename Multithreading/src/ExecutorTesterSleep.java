import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorTesterSleep {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(() -> sleepThenPrint());

        System.out.println("Back in main");
        executorService.shutdown();
    }

    private static void sleepThenPrint(){
        try{
            TimeUnit.SECONDS.sleep(2);

        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("top o' the stack");
    }
}
