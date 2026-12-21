package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FunctionTest {

    @Test
    void linearFunction() {
        LinearFunction f = new LinearFunction(2, 3, 0, 10);

        assertEquals(11, f.calculate(4), 1e-9);
    }

    @Test
    void sinFunction() {
        SinFunction f = new SinFunction(2, 1, 0, 10);

        assertEquals(2, f.calculate(Math.PI / 2), 1e-9);
    }

    @Test
    void rationalFunction() {
        RationalFunction f = new RationalFunction(2, 1, 1, 1, 0, 10);

        assertEquals(1.75, f.calculate(3), 1e-9);
    }

    @Test
    void exponentialFunction() {
        ExponentialFunction f = new ExponentialFunction(2, 3, 0, 10);

        assertEquals(5, f.calculate(0), 1e-9);
    }

    @Test
    void bounds() {
        LinearFunction f = new LinearFunction(2, 3, -1, 5);

        assertEquals(-1, f.getLeftBound(), 1e-9);
        assertEquals(5, f.getRightBound(), 1e-9);
        assertEquals(1, f.calculate(-1), 1e-9);
        assertEquals(13, f.calculate(5), 1e-9);
    }

    @Test
    void wrongBounds() {
        assertThrows(IllegalArgumentException.class,
                () -> new LinearFunction(2, 3, 5, 1));
    }

    @Test
    void argumentOutsideBounds() {
        LinearFunction f = new LinearFunction(2, 3, 0, 10);

        assertThrows(IllegalArgumentException.class,
                () -> f.calculate(-1));

        assertThrows(IllegalArgumentException.class,
                () -> f.calculate(11));
    }

    @Test
    void sinOutsideBounds() {
        SinFunction f = new SinFunction(2, 1, 0, 10);

        assertThrows(IllegalArgumentException.class,
                () -> f.calculate(-1));
    }

    @Test
    void rationalOutsideBounds() {
        RationalFunction f = new RationalFunction(2, 1, 1, 1, 0, 10);

        assertThrows(IllegalArgumentException.class,
                () -> f.calculate(11));
    }

    @Test
    void exponentialOutsideBounds() {
        ExponentialFunction f = new ExponentialFunction(2, 3, 0, 10);

        assertThrows(IllegalArgumentException.class,
                () -> f.calculate(11));
    }

    @Test
    void zeroDenominator() {
        assertThrows(IllegalArgumentException.class,
                () -> new RationalFunction(2, 1, 1, -2, 0, 10));

        assertThrows(IllegalArgumentException.class,
                () -> new RationalFunction(2, 1, 0, 0, 0, 10));
    }
}