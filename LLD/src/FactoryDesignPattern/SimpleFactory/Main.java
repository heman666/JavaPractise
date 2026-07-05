package FactoryDesignPattern.SimpleFactory;

public class Main {
    public static void main(String[] args) {
        Shape circleOb1 = SimpleShapeFactory.shapeFactory("Circle");
        assert circleOb1 != null;
        System.out.println(circleOb1);

        Shape squareOb1 = SimpleShapeFactory.shapeFactory("Square");
        assert squareOb1 != null;
        System.out.println(squareOb1);
    }
}
