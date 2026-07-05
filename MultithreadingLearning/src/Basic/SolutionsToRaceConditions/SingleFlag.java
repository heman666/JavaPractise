package Basic.SolutionsToRaceConditions;

public class SingleFlag {
    private boolean flag = false;
    private int counter = 0;

    public void increment(){
        while(flag){

        }

        flag = true;

        counter++;

        flag = false;

    }

    public static void main(String[] args) throws InterruptedException {
        SingleFlag obj = new SingleFlag();

        Runnable task = () -> {
            for(int i = 0;i<10;i++){
                obj.increment();
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(obj.counter);
    }

}
