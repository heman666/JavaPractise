package FactoryDesignPattern.SimpleFactory;

public class Circle implements Shape{
    @Override
    public void computeArea() {
        System.out.println("Circle Area");
    }

    @Override
    public void draw() {
        System.out.println("Draw circle");
    }
}
