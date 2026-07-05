package Basic;

public class RaceCondition {

    int count = 0;

    public static void main(String[] args) throws InterruptedException {

        SharedData data = new SharedData();

        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                data.count++; // THE RACE CONDITION HAPPENS HERE
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final count: " + data.count);

    }

}

class SharedData {
    public int count = 0; // Shared variable
}