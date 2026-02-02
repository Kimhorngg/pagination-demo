package exceptions.throwss;

public class Main {
    public static void main(String[] args) {
        Calculator cal = new CalculatorImpl();

        try{
            System.out.println(cal.divide(4,7));
            System.out.println(cal.divide(4,0));
        }catch(ArithmeticException e){
            System.out.println("Error: "+e.getMessage());
        }

    }
}
