package FactoryDesignPattern.FactoryMethodPattern;

import FactoryDesignPattern.SimpleFactory.Circle;
import FactoryDesignPattern.SimpleFactory.Shape;

public class CircleFactory implements ShapeFactory{
    @Override
    public Shape createShape() {
        return new Circle();
    }
}
