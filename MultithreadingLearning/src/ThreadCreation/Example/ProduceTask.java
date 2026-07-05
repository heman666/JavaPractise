package ThreadCreation.Example;

public class ProduceTask implements Runnable{

    SharedResource sharedResource;

    ProduceTask(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        System.out.println("Producer thread: " + Thread.currentThread().getName());
        try {
            Thread.sleep(50000);
        }catch(Exception E){

        }
        this.sharedResource.addItem();
    }
}
