package Inheritance;

public class Parent {
    private int a;
    private double b;

    public Parent(){}
    public Parent(int a, double b){
        this.a = a;
        this.b = b;
    }

    public int getA(){
        return a;
    }
    public void setA(int a){
        this.a = a;
    }
    public double getB(){
        return b;
    }
    public void setB(double b){
        this.b = b;
    }

}
