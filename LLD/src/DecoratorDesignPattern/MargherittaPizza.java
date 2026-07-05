package DecoratorDesignPattern;

public class MargherittaPizza implements BasePizza{
    @Override
    public String getDescription() {
        return "Margheritta Pizza";
    }

    @Override
    public double getCost() {
        return 100;
    }
}
