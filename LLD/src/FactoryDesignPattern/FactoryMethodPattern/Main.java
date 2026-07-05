package FactoryDesignPattern.FactoryMethodPattern;

import FactoryDesignPattern.SimpleFactory.Shape;
import FactoryDesignPattern.SimpleFactory.ShapeType;

public class Main {

    public static void main(String[] args) {
        Shape circleOb = ShapeFactory.getShape(ShapeType.CIRCLE);
        System.out.println(circleOb);
        circleOb.draw();
    }
}
