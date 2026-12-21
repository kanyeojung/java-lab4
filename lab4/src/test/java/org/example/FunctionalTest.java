package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FunctionalTest {

    @Test
    void sumLinear() {
        LinearFunction f = new LinearFunction(2, 1, 0, 2);
        SumFunctional<LinearFunction> sum = new SumFunctional<>();

        assertEquals(9, sum.calculate(f), 1e-9);
    }

    @Test
    void sumSin() {
        SinFunction f = new SinFunction(2, 1, 0, Math.PI);
        SumFunctional<SinFunction> sum = new SumFunctional<>();

        assertEquals(2, sum.calculate(f), 1e-9);
    }

    @Test
    void integralLinear() {
        LinearFunction f = new LinearFunction(2, 1, 0, 2);

        IntegralFunctional<LinearFunction> integral =
                new IntegralFunctional<>(0, 2);

        assertEquals(6, integral.calculate(f), 1e-6);
    }

    @Test
    void integralSin() {
        SinFunction f = new SinFunction(1, 1, 0, Math.PI);

        IntegralFunctional<SinFunction> integral =
                new IntegralFunctional<>(0, Math.PI);

        assertEquals(2, integral.calculate(f), 1e-6);
    }

    @Test
    void integralInsideBounds() {
        LinearFunction f = new LinearFunction(2, 1, 0, 10);

        IntegralFunctional<LinearFunction> integral =
                new IntegralFunctional<>(1, 2);

        assertEquals(4, integral.calculate(f), 1e-6);
    }

    @Test
    void wrongIntegralBounds() {
        assertThrows(IllegalArgumentException.class,
                () -> new IntegralFunctional<LinearFunction>(5, 1));
    }

    @Test
    void integralOutsideBounds() {
        LinearFunction f = new LinearFunction(2, 1, 0, 2);

        IntegralFunctional<LinearFunction> integral =
                new IntegralFunctional<>(-1, 3);

        assertThrows(IllegalArgumentException.class,
                () -> integral.calculate(f));
    }

    @Test
    void equalIntegralBounds() {
        LinearFunction f = new LinearFunction(2, 1, 0, 2);

        IntegralFunctional<LinearFunction> integral =
                new IntegralFunctional<>(1, 1);

        assertEquals(0, integral.calculate(f), 1e-9);
    }
}