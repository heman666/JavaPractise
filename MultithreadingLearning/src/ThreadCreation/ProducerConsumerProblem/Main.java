package ThreadCreation.ProducerConsumerProblem;

public class Main {

    public static void main(String[] args) {
        SharedResource res = new SharedResource(4);

        Thread producerThread = new Thread(
            () -> {
                try {
                    for (int i = 1; i <= 6; i++) {
                        res.addItem(i);
                    }
                } catch (Exception e) {
                    System.out.println("Exception: " + e.getLocalizedMessage() + " from producer thread");
                }
            });

        Thread consumerThread = new Thread(
                () -> {
                    try {
                        for (int i = 1; i <= 6; i++) {
                            res.removeItem();
                        }
                    } catch (Exception e) {
                        System.out.println("Exception: " + e.getLocalizedMessage() + " from consumer thread");
                    }
                });

        producerThread.start();
        consumerThread.start();
    }
}
