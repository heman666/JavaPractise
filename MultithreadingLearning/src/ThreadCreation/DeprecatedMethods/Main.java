package ThreadCreation.DeprecatedMethods;

public class Main {
    public static void main(String[] args) {
        System.out.println("Started Main Thread");
        SharedResource res = new SharedResource();

        Thread th1 = new Thread(res::produce);

        Thread th2 = new Thread(() -> {
            res.produce();
        });

        th1.start();
        th2.start();

        System.out.println("Suspending th1 thread");
        th1.suspend();


    }
}
