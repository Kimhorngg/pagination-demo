package Polymorphism;

public class Sqaure extends Shape{
    private double side;

    public Sqaure(double side) {
        this.side = side;
    }

    public void Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }

}
