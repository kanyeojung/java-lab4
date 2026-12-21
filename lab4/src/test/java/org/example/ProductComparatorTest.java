package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductComparatorTest {

    @Test
    void compareByName() {
        Product p1 = new Product("Бананы", "Свежие");
        Product p2 = new Product("Яблоки", "Зеленые");

        ProductComparator comparator = new ProductComparator();

        assertTrue(comparator.compare(p1, p2) < 0);
        assertTrue(comparator.compare(p2, p1) > 0);
    }

    @Test
    void compareByDescription() {
        Product p1 = new Product("Яблоки", "Зеленые");
        Product p2 = new Product("Яблоки", "Красные");

        ProductComparator comparator = new ProductComparator();

        assertTrue(comparator.compare(p1, p2) < 0);
    }

    @Test
    void equalProducts() {
        Product p1 = new Product("Яблоки", "Зеленые");
        Product p2 = new Product("Яблоки", "Зеленые");

        ProductComparator comparator = new ProductComparator();

        assertEquals(0, comparator.compare(p1, p2));
    }
}