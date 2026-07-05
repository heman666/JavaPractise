package FactoryDesignPattern.SimpleFactory;

public class SimpleShapeFactory {
    public static Shape shapeFactory(String shape){
        if(shape.equalsIgnoreCase("circle")){
            return new Circle();
        }
        else if(shape.equalsIgnoreCase("square")){
            return new Square();
        }
        else{
            return null;
        }
    }
}
