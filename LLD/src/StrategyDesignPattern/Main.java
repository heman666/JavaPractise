package StrategyDesignPattern;

public class Main {
    public static void main(String[] args) {

        // BY Junior Method's Implementation
//        CheckoutService service = new CheckoutService();
//        System.out.println(service.calculateTotal(100, "EMPLOYEE", false));


    // Senior Approach
        PriceStrategy bfStrategy = new BlackFridayStrategy();
        CheckoutService service = new CheckoutService(bfStrategy);

        System.out.println(service.calculateTotal(100));
    }
}
