package ThreadCreation.Example;

public class Main {

    public static void main(String[] args) {
        System.out.println("In main method");

        SharedResource res1 = new SharedResource();
        Thread producerThread = new Thread(new ProduceTask(res1));

        Thread consumerThread = new Thread(new ConsumeTask(res1));

        producerThread.start();
        consumerThread.start();

        System.out.println("In main method - END");
    }
}
