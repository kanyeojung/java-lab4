package org.example;

public class QuadraticTrinomial {
    private double a;
    private double b;
    private double c;

    public QuadraticTrinomial(double a, double b, double c) {
        if (a == 0) {
            throw new IllegalArgumentException("a не должно быть равно 0");
        }

        this.a = a;
        this.b = b;
        this.c = c;

    }

    public double[] solve() {
        double d = b*b - 4*a*c;

        if(d < 0) {
            return new double[0];
        }

        if(d == 0) {
            return new double[]{-b / (2*a)};
        }

        double x1 = (-b - Math.sqrt(d))/(2*a);
        double x2 = (-b + Math.sqrt(d))/(2*a);

        return new double[]{x1, x2};
    }
}
