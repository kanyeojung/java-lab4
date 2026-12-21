package org.example;

public abstract class AbstractFunction implements Function {
    private double left;
    private double right;

    public AbstractFunction(double left, double right) {
        if (left > right) {
            throw new IllegalArgumentException("Неверные границы отрезка");
        }

        this.left = left;
        this.right = right;
    }

    @Override
    public double getLeftBound() {
        return left;
    }

    @Override
    public double getRightBound() {
        return right;
    }

    protected void checkArgument(double x) {
        if (x < left || x > right) {
            throw new IllegalArgumentException("Аргумент вне отрезка");
        }
    }
}
