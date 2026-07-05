package DecoratorDesignPattern;

public class CheeseDecorator extends PizzaDecorator{
    public CheeseDecorator(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return this.pizza.getDescription() + " Extra Cheese";
    }

    @Override
    public double getCost() {
        return this.pizza.getCost() + 50;
    }
}
