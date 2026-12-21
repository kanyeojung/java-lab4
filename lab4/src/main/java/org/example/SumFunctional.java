package org.example;

public class SumFunctional <T extends Function> implements Functional <T> {

    @Override
    public double calculate(T function) {
        double a = function.getLeftBound();
        double b = function.getRightBound();

        double middle = (a + b) / 2;

        return function.calculate(a) + function.calculate(middle) + function.calculate(b);
    }
}
