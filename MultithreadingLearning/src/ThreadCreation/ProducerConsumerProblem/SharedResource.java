package ThreadCreation.ProducerConsumerProblem;

import java.util.LinkedList;
import java.util.Queue;

public class SharedResource {

    public Queue<Integer> sharedResource;
    public final int bufferSize;

    SharedResource(int buffer){
        this.sharedResource = new LinkedList<>();
        this.bufferSize = buffer;
    }

    public synchronized void addItem(int item) throws Exception{

        while(this.sharedResource.size() == this.bufferSize){
                System.out.println("Shared resource is full. Wait for consumer thread to finish some tasks");
                wait();
        }

        sharedResource.add(item);
        notifyAll();
    }

    public synchronized void removeItem() throws Exception {

        while (this.sharedResource.isEmpty()) {
            System.out.println("Shared resource is empty. Wait for producer thread to add some tasks");
            wait();
        }
        int item = sharedResource.poll();
        System.out.println("Consumed Item: " + item);
        notifyAll();
    }
}
