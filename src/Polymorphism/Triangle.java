package Polymorphism;

public class Triangle extends Shape{
    private double a, b ,c,height;
    public Triangle(double a,double b, double c, double height){
        this.a = a;
        this.b = b;
        this.c = c;
        this.height = height;
    }
    @Override
    public double area() {
        return 0.5 *b*height;
    }

    @Override
    public double perimeter() {
        return a+b+c;
    }
}
