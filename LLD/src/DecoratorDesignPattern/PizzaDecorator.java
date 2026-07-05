package DecoratorDesignPattern;

public abstract class PizzaDecorator implements BasePizza {
    BasePizza pizza;

    public PizzaDecorator(BasePizza pizza){
        this.pizza = pizza;
    }
}
