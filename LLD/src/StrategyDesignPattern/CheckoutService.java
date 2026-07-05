package StrategyDesignPattern;

public class CheckoutService {
    private PriceStrategy priceStrategy;

    public CheckoutService(PriceStrategy priceStrategy){
        this.priceStrategy = priceStrategy;
    }

    // Junior Approach
//    public double calculateTotal(double amount, String userType, boolean isBlackFriday){
//        if(isBlackFriday){
//            return amount * 0.6;
//        }
//        else if("PRIME".equals(userType)){
//            return amount * 0.8;
//        }
//        else if("EMPLOYEE".equals(userType)){
//            return amount * 0.9;
//        }else{
//            return amount;
//        }
//    }

    //Senior Approach
    public double calculateTotal(double amount){
        return priceStrategy.calculateTotalPrice(amount);
    }

    public void setPriceStrategy(PriceStrategy priceStrategy) {
        this.priceStrategy = priceStrategy;
    }
}
