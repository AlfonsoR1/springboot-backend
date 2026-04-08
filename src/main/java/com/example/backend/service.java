package com.example.backend;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class service {

    private final List<model> products = new ArrayList<>();

    public service() {
        products.add(new model(1, "Laptop", 899.99));
        products.add(new model(2, "Mouse", 24.99));
        products.add(new model(3, "Keyboard", 59.99));
    }

    public List<model> getProducts() {
        return products;
    }

    public model getProductById(int id) {
        model foundProduct = null;

        for (model product : products) {
            if (product.getId() == id) {
                foundProduct = product;
            }
        }

        return foundProduct;
    }

    public model addProduct(model product) {
        products.add(product);
        return product;
    }
}