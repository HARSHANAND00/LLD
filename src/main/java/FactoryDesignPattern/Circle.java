package FactoryDesignPattern;

public class Circle implements Shape{
    int radius;
    Circle(int radius){
        this.radius=radius;
    }

    @Override
    public int compute() {
        return (int)(3.14*(Math.pow(radius,2)));
    }
    public void Draw(){
        System.out.println("Drawing a circle");
    }
}

