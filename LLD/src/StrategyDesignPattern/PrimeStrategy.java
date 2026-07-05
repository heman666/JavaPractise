package StrategyDesignPattern;

public class PrimeStrategy extends PriceStrategy{
    @Override
    public double calculateTotalPrice(double amount) {
        return amount * 0.7;
    }
}
