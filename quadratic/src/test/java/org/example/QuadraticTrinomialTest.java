package org.example;
import org.junit.jupiter.api.Test;
import  static org.junit.jupiter.api.Assertions.*;

class QuadraticTrinomialTest {

    @Test
    void twoRoots() {
        QuadraticTrinomial q = new QuadraticTrinomial(1, -5, 6);
        assertArrayEquals(new double[]{2,3}, q.solve(), 1e-9);
    }

    @Test
    void oneRoot() {
        QuadraticTrinomial q = new QuadraticTrinomial(1, -4, 4);
        assertArrayEquals(new double[]{2}, q.solve(), 1e-9);
    }

    @Test
    void zeroRoots() {
        QuadraticTrinomial q = new QuadraticTrinomial(1, 0, 1);
        assertEquals(0, q.solve().length);
    }

    @Test
    void negativeCoefficient() {
        QuadraticTrinomial q = new QuadraticTrinomial(-1, 5, -6);
        assertArrayEquals(new double[]{3, 2}, q.solve(), 1e-9);
    }

    @Test
    void zeroCoefficient() {
        assertThrows(IllegalArgumentException.class, () -> new QuadraticTrinomial(0, 2, 3));
    }
}
