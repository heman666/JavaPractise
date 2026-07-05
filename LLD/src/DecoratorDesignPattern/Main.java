package DecoratorDesignPattern;

public class Main {
    public static void main(String[] args) {
        BasePizza pizza = new MargherittaPizza();
        pizza = new CheeseDecorator(pizza);
        pizza = new PaneerDecorator(pizza);

        System.out.println(pizza.getDescription() + ": " + pizza.getCost());
    }
}
