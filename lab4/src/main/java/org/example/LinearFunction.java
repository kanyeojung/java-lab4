package org.example;

public class LinearFunction extends AbstractFunction{
    private double a;
    private double b;

    public LinearFunction(double a, double b, double left, double right) {
        super(left,right);

        this.a = a;
        this.b = b;
    }

    @Override
    public double calculate(double x) {
        checkArgument(x);

        return a*x+b;
    }
}
