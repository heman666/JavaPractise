package FactoryDesignPattern.AbstractFactoryMethodPattern;

public class LuxuryCarFactory implements CarFactory{
    @Override
    public CarInterior createInterior() {
        return new LuxuryInterior();
    }

    @Override
    public CarExterior createExterior() {
        return new LuxuryExterior();
    }
}
