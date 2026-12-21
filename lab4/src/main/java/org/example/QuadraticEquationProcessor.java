package org.example;

public class QuadraticEquationProcessor {
    private QuadraticTrinomial equation;

    public QuadraticEquationProcessor(QuadraticTrinomial equation) {
        this.equation = equation;
    }

    public double getMaxRoot() {
        double[] roots = equation.solve();

        if(roots.length == 0) {
            throw new IllegalArgumentException("Корней нет");
        }

        if(roots.length == 1) {
            return roots[0];
        }

        return Math.max(roots[0], roots[1]);
    }
}
