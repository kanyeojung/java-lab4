package org.example;
import java.util.Arrays;
import java.util.Comparator;

public class ComparatorDemo {
    public static <T extends Product> void sortGoods(T[] goods, Comparator<? super T> comparator) {
        Arrays.sort(goods, comparator);
    }
}
