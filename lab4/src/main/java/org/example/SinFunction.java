package org.example;

public class SinFunction extends AbstractFunction{
    private double a;
    private double b;

    public SinFunction(double a, double b, double left, double right) {
        super(left,right);

        this.a = a;
        this.b = b;
    }

    @Override
    public double calculate(double x) {
        checkArgument(x);

        return a * Math.sin(b*x);
    }
}
