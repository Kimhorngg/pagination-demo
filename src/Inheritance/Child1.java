package Inheritance;

public class Child1 extends Parent {
    private String c;
    public Child1 (int a, double b, String c){
        super(a,b);
        this.c = c;
    }
    public void setC(String c){
        this.c = c;
    }

    public String getC() {
        return c;
    }
}
