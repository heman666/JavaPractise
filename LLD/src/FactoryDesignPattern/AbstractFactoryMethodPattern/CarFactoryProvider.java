package FactoryDesignPattern.AbstractFactoryMethodPattern;

public class CarFactoryProvider {
    public static CarFactory getFactory(String type){
        if(type.equalsIgnoreCase("economy")){
            return new EconomyCarFactory();
        }
        else if(type.equalsIgnoreCase("luxury")){
            return new LuxuryCarFactory();
        }
        else{
            throw new IllegalStateException("The car type doesn't exist");
        }
    }
}
