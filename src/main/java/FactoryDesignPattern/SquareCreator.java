package FactoryDesignPattern;

public class SquareCreator implements ShapeFactory{
    public Shape createShape(){
        return new Square(3,4);
    }
}
