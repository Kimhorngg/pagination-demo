package exceptions.throwss;

public class CalculatorImpl implements Calculator{

    @Override
    public double divide(double a, double b) throws ArithmeticException {
        if(b == 0){
            throw new ArithmeticException("cannot divide by 0");
        }
        return a/b;
    }
}
