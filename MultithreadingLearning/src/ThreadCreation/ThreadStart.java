package ThreadCreation;

public class ThreadStart {
    public static void main(String[] args) {
        RunnableImpl runImpl = new RunnableImpl();
        Thread th = new Thread(runImpl);
        th.start();
        System.out.println("Thread Name from Main method"+ Thread.currentThread().getName());
    }
}
