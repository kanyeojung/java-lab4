package org.example;
import java.util.Comparator;

public class ProductComparator implements Comparator<Product>{

    @Override
    public int compare(Product p1, Product p2) {
        int result = p1.getName().compareTo(p2.getName());

        if (result != 0) {
            return result;
        }

        return p1.getDescription().compareTo(p2.getDescription());
    }
}
