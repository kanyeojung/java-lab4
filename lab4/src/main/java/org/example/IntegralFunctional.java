package org.example;

public class IntegralFunctional<T extends Function> implements Functional<T> {

    private double a;
    private double b;

    public IntegralFunctional(double a, double b) {
        if (a > b) {
            throw new IllegalArgumentException("Неверные пределы интегрирования");
        }

        this.a = a;
        this.b = b;
    }

    @Override
    public double calculate(T function) {
        if(a < function.getLeftBound() || b > function.getRightBound()) {
            throw new IllegalArgumentException("Интегрирование вне области определения");
        }

        int n = 10000;
        double h = (b - a) / n;
        double sum = 0;

        for (int i = 0; i < n; i++) {
            double x = a + (i + 0.5) * h;

            sum += function.calculate(x) * h;
        }

        return sum;
    }
}
