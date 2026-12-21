package org.example;

public class RationalFunction extends AbstractFunction{
    private double a;
    private double b;
    private double c;
    private double d;

    public RationalFunction(double a, double b, double c, double d, double left, double right) {
        super(left,right);

        if (c == 0 && d == 0) {
            throw new IllegalArgumentException("Знаменатель равен нулю");
        }

        if (c !=0) {
            double x = -d/c;

            if (x >= left && x <= right) {
                throw new IllegalArgumentException("Знаменатель обращается в ноль на отрезке");
            }
        }

        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    @Override
    public double calculate(double x) {
        checkArgument(x);

        return (a*x+b)/(c*x+d);
    }
}
