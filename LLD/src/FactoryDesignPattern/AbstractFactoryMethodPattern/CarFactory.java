package FactoryDesignPattern.AbstractFactoryMethodPattern;

public interface CarFactory {

    CarInterior createInterior();
    CarExterior createExterior();

    default void produceCompleteCar(){
        CarExterior exterior = createExterior();
        CarInterior interior = createInterior();


    }
}
