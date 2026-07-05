package ThreadCreation;

public class ThreadStart2 {

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            System.out.println("Creating a thread using the functional interface");
        });

        thread1.start();
    }

}
