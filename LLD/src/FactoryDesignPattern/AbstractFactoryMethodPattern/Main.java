package FactoryDesignPattern.AbstractFactoryMethodPattern;

public class Main {
    public static void main(String[] args) {
        CarFactory factory = CarFactoryProvider.getFactory("Economy");
        factory.produceCompleteCar();
    }
}
