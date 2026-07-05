package FactoryDesignPattern.FactoryMethodPattern;
import FactoryDesignPattern.SimpleFactory.Shape;
import FactoryDesignPattern.SimpleFactory.ShapeType;

public interface ShapeFactory {
    Shape createShape();

    static Shape getShape(ShapeType shape){
        if(shape == ShapeType.CIRCLE){
            ShapeFactory factory = new CircleFactory();
            return factory.createShape();
        }
        else if(shape == ShapeType.SQUARE){
            ShapeFactory factory = new SquareFactory();
            return factory.createShape();
        }
        else{
            throw new IllegalStateException("Shape type doesn't exist");
        }
    }

}
