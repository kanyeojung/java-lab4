package org.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuadraticEquationProcessorTest {

    @Test
    void twoRoots() {
        QuadraticTrinomial q = new QuadraticTrinomial(1, -5, 6);
        QuadraticEquationProcessor p =  new QuadraticEquationProcessor(q);
        assertEquals(3, p.getMaxRoot(), 1e-9);
    }

    @Test
    void oneRoot() {
        QuadraticTrinomial q = new QuadraticTrinomial(1, -4, 4);
        QuadraticEquationProcessor p =  new QuadraticEquationProcessor(q);

        assertEquals(2, p.getMaxRoot(), 1e-9);
    }

    @Test
    void noRoots() {
        QuadraticTrinomial q = new QuadraticTrinomial(1, 0, 1);
        QuadraticEquationProcessor p =  new QuadraticEquationProcessor(q);

        assertThrows(IllegalArgumentException.class, () -> p.getMaxRoot());
    }

    @Test
    void negativeCoefficient() {
        QuadraticTrinomial q = new QuadraticTrinomial(1, -5, 6);
        QuadraticEquationProcessor p =  new QuadraticEquationProcessor(q);

        assertEquals(3, p.getMaxRoot(), 1e-9);
    }
}
