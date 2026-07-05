package ObserverDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class ObserverManager{
    private List<StockObserver> observers = new ArrayList<>();

    public void register(StockObserver o){
        observers.add(o);
    }

    public void unregister(StockObserver o){
        observers.remove(o);
    }

    public void publish(String productId){
        for (StockObserver observer: observers){
            observer.update(productId);
        }
    }
}
