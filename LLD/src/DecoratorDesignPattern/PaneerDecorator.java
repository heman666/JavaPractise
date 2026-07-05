package DecoratorDesignPattern;

public class PaneerDecorator extends PizzaDecorator{
    public PaneerDecorator(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return this.pizza.getDescription() + " Paneer";
    }

    @Override
    public double getCost() {
        return this.pizza.getCost() + 100;
    }
}
