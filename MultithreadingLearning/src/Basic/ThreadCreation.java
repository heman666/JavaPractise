package Basic;

public class ThreadCreation {
    public static void main(String[] args) {
        Thread t1 = new Thread(
                () -> {
                    for(int i = 0;i<10;i++){
                        System.out.println("TaskA: " +i);
                        try{
                            Thread.sleep(1000);
                        }catch (InterruptedException e){

                        }
                    }
                    System.out.println(Thread.currentThread().getName());
                }
        );

        t1.start();


        Thread t2 = new Thread(
                () -> {
                    for(int i = 0;i<10;i++){
                        System.out.println("TaskB: " + i);
                        try{
                            Thread.sleep(1000);
                        }catch (InterruptedException e){

                        }
                    }
                    System.out.println(Thread.currentThread().getName());
                }
        );

        t2.start();

        System.out.println(Thread.currentThread().getName());

    }
}
