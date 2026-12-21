package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComparatorDemoTest {

    @Test
    void sortProducts() {
        Product p1 = new Product("Яблоки", "Красные");
        Product p2 = new Product("Бананы", "Свежие");
        Product p3 = new Product("Яблоки", "Зеленые");

        Product[] goods = {p1, p2, p3};

        ComparatorDemo.sortGoods(goods, new ProductComparator());

        assertSame(p2, goods[0]);
        assertSame(p3, goods[1]);
        assertSame(p1, goods[2]);
    }

    @Test
    void sortWeightedProducts() {
        WeightedProduct p1 =
                new WeightedProduct("Яблоки", "Красные");

        WeightedProduct p2 =
                new WeightedProduct("Бананы", "Свежие");

        WeightedProduct[] goods = {p1, p2};

        ComparatorDemo.sortGoods(goods, new ProductComparator());

        assertSame(p2, goods[0]);
        assertSame(p1, goods[1]);
    }

    @Test
    void emptyArray() {
        Product[] goods = new Product[0];

        ComparatorDemo.sortGoods(goods, new ProductComparator());

        assertEquals(0, goods.length);
    }
}