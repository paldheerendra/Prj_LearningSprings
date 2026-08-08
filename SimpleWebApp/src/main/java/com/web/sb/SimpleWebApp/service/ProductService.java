package com.web.sb.SimpleWebApp.service;

import com.web.sb.SimpleWebApp.model.Product;
import com.web.sb.SimpleWebApp.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {


    List<Product> products = new ArrayList<>( List.of(
            new Product(1, "Product 1", 10.0),
            new Product(2, "Product 2", 20.0),
            new Product(3, "Product 3", 30.0)
    ));
    // Logic to retrieve products from a database or any other source
    public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(int id) {

        return products.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElse(null); // or throw an exception if the product is not found
    }


    public void addProduct(Product product) {
        products.add(product);
    }

    public void updateProduct(int id, Product product) {
        products.set(products.indexOf(getProductById(id)), product);
    }

    public void deleteProduct(int id) {
        products.removeIf(product -> product.getId() == id);
    }
}
