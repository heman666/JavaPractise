package ThreadCreation.Example;

public class SharedResource {

    boolean isItemAvailable = false;

    public synchronized void addItem(){
        isItemAvailable = true;
        System.out.println("Item added by: " + Thread.currentThread().getName() + " and invkoing all the threads");
        notifyAll();
    }


    public synchronized void consumeItem(){
        System.out.println("ConstumeItem Method invoked by: " + Thread.currentThread().getName());


        while(!isItemAvailable){
            try {
                System.out.println("Thread - " + Thread.currentThread().getName() + " is waiting now");
                wait();
            }catch (Exception e){

            }
        }

        System.out.println("Item consumed by: " + Thread.currentThread().getName());
        isItemAvailable = false;
    }


}
