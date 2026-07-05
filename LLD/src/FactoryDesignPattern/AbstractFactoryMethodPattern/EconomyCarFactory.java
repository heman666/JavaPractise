package FactoryDesignPattern.AbstractFactoryMethodPattern;

public class EconomyCarFactory implements CarFactory{
    @Override
    public CarInterior createInterior() {
        return new EconomyInterior();
    }

    @Override
    public CarExterior createExterior() {
        return new EconomyExterior();
    }
}
