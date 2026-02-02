package Polymorphism;

public class Main {
    static void main(String[] args) {
        Shape shape1 = new Circle(6.7);
        System.out.printf("Area of Circle: %.2f\n", shape1.area());
        System.out.printf("Perimeter of Circle: %.2f\n", shape1.perimeter());

        Shape shape2 = new Rectangle(12.5, 7.2);
        System.out.printf("Area of Rectangle: %.2f\n", shape2.area());
        System.out.printf("Perimeter Rectangle: %.2f\n", shape2.perimeter());

        Shape shape3 = new Sqaure(10);
        System.out.printf("Area of Sqaure: %.2f\n", shape3.area());
        System.out.printf("Perimeter of Sqaure: %.2f\n", shape3.perimeter());

        Shape shape4 = new Triangle(3, 4, 5, 6);
        System.out.printf("Area of Triangle: %.2f\n", shape4.area());
        System.out.printf("Perimeter of Triangle: %.2f\n", shape4.perimeter());

    }
}

