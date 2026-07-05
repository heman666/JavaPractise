package StrategyDesignPattern;

public class BlackFridayStrategy extends PriceStrategy{

    @Override
    public double calculateTotalPrice(double amount){
        return amount * 0.6;
    }
}
