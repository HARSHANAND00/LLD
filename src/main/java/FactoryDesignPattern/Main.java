package FactoryDesignPattern;

public class Main {
    public static void main(String[] args) {
        Shape Circle = getShapeInstance(ShapeEnum.CIRCLE);
        Shape Square= getShapeInstance(ShapeEnum.SQUARE);
        Circle.Draw();
        System.out.println(Circle.compute());
        Square.Draw();
        System.out.println(Square.compute());
    }

    private static Shape getShapeInstance(ShapeEnum shapeType) {
        if (shapeType == null) {
            return null;
        }

        Shape shape;
        switch (shapeType) {
            case CIRCLE:
                ShapeFactory circleCreator = new CircleCreator();
                shape = circleCreator.createShape();
                break;

            case SQUARE:
                ShapeFactory squareCreator = new SquareCreator();
                shape = squareCreator.createShape();
                break;

            default:
                throw new IllegalStateException("ShapeType doesn't exist.");
        }
        return shape;
    }
}

