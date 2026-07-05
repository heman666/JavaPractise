package ObserverDesignPattern;

public interface StockSubject {
    void registerObserver(StockObserver o);
    void unregisterObserver(StockObserver o);
    void notifyObservers(String productId);
}
