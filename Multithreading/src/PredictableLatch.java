import java.util.concurrent.*;

public class PredictableLatch {
    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        CountDownLatch latch = new CountDownLatch(1);

        executorService.execute(() -> waitForLatchThenPrint(latch));

        System.out.println("Back in main");
        latch.countDown();

        executorService.shutdown();

    }

    private static void waitForLatchThenPrint(CountDownLatch latch){
        try {
            latch.await();
        }catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("Top of the stack");
    }
}
