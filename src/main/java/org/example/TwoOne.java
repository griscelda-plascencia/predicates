package org.example;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class TwoOne {

    public static void printProducts(List<Product> products, Predicate<Product> predicate) {
        products.stream()
                .filter(predicate)
                .forEach(System.out::println);
    }


        public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("product1", 2.55, "food", "A"));
        products.add(new Product("product2", 999.55, "electronics", "A"));
        products.add(new Product("product3", 1000.55, "food", "A"));

        Predicate<Product> priceGreaterThan1000 = product -> product.price > 1000;
        Predicate<Product> productUnderElectronics = product -> Objects.equals(product.category, "electronics");

        printProducts(products, priceGreaterThan1000);
        printProducts(products, productUnderElectronics);
    }
}


