package Basic.SolutionsToRaceConditions;

public class ProducerConsumerSynchronized {

    private String storedItem = "";
    private boolean hasItem = false;

    public synchronized void produce(String item) throws InterruptedException {
        System.out.println("Thread: " + Thread.currentThread().getName() + " has entered produce method");

        if(hasItem){
           wait();
        }
        storedItem = item;
        hasItem = true;
        System.out.println("Thread: " + Thread.currentThread().getName() + " has added " + item);
        notify();
    }

    public synchronized String consume() throws InterruptedException {
        System.out.println("Thread: " + Thread.currentThread().getName() + " has entered consume method");
        if(!hasItem){
            wait();
        }
        String returnItem = storedItem;
        storedItem = "";
        hasItem = false;
        System.out.println("Thread: " + Thread.currentThread().getName() + " has consumed " + returnItem);
        notify();
        return returnItem;
    }

    public static void main(String[] args) throws InterruptedException {

        ProducerConsumerSynchronized obj = new ProducerConsumerSynchronized();
        Runnable producer = () -> {
          for(int i = 0; i<5;i++){
              try {
                  obj.produce("Item" + (i+1));
              } catch (InterruptedException e) {
                  throw new RuntimeException(e);
              }
          }
        };

        Runnable consumer = () -> {
            for(int i = 0; i<5;i++ ){
                try {
                    obj.consume();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread t1 = new Thread(producer);
        Thread t2 = new Thread(consumer);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Exiting thread: " + Thread.currentThread().getName());

    }
}
