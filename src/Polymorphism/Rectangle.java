package Polymorphism;

public class Rectangle extends Shape{
    private double width , length;

    public Rectangle (double width, double length){
        this.width = width;
        this.length = length;
    }
    @Override
    public double area(){
       return width*length;
    }

    @Override
    public double perimeter(){
        return width*length*2;
    }
}
