package ObserverDesignPattern;

public class ProductNotifier implements StockSubject{
    private final Product product;

    private final NotificationDelegate delegate;


    public ProductNotifier(Product product, NotificationDelegate delegate) {
        this.product = product;
        this.delegate = delegate;
    }

    public void updateStock(int newQuantity){
        int oldQuantity = product.getQuantity();

        product.setQuantity(newQuantity);

        boolean wasOutOfStock = (oldQuantity <= 0);
        boolean isNowInStock = (newQuantity > 0);

        if(wasOutOfStock && isNowInStock){
            System.out.println("Notifier detected stock change for product: " + product.getName());
            this.notifyObservers(product.getName());
        }
    }

    @Override
    public void registerObserver(StockObserver o) {
        this.delegate.register(o);
    }

    @Override
    public void unregisterObserver(StockObserver o) {
        this.delegate.unregister(o);
    }

    @Override
    public void notifyObservers(String productId) {
        this.delegate.publish(productId);
    }
}
