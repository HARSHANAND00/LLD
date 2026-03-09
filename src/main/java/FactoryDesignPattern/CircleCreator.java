package FactoryDesignPattern;

public class CircleCreator implements ShapeFactory {
    public Shape createShape(){
        return new Circle(2);
    }
}
