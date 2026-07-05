package FactoryDesignPattern.FactoryMethodPattern;

import FactoryDesignPattern.SimpleFactory.Shape;
import FactoryDesignPattern.SimpleFactory.Square;

public class SquareFactory implements ShapeFactory{
    @Override
    public Shape createShape() {
        return new Square();
    }
}
