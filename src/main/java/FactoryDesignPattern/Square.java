package FactoryDesignPattern;

public class Square implements Shape{
    int l;int b;
    Square(int l,int b){
        this.l=l;
        this.b=b;
    }

    @Override
    public int compute() {
        return l*b;
    }
    public void Draw(){
        System.out.println("Drawing a square");
    }
}