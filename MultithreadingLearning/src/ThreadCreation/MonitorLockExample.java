package ThreadCreation;

public class MonitorLockExample {

    public synchronized void task1(){
        try {
            System.out.println("Inside the task1. The thread will go to sleep");
            Thread.sleep(10000);
        }catch (Exception e){

        }
    }

    public void task2(){
        System.out.println("Task2, but before synchronized");
        synchronized (this){
            System.out.println("Task2: Inside the synchronized");
        }
    }

    public void task3(){
        System.out.println("implementing task3");
    }


}
