package StrategyDesignPattern;

public class EmployeeStrategy extends PriceStrategy{
    @Override
    public double calculateTotalPrice(double amount) {
        return amount * 0.9;
    }
}
