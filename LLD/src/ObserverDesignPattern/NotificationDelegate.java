package ObserverDesignPattern;

public interface NotificationDelegate {
    void register(StockObserver o);
    void unregister(StockObserver o);
    void publish(String productName);
}
