package ThreadCreation;

public class ThreadSubClass extends Thread{
    @Override
    public void run(){
        System.out.println("Code executed by: " + Thread.currentThread().getName());
    }
}
