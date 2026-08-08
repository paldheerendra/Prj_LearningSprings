package com.web.sb.SimpleWebApp.service;

import com.web.sb.SimpleWebApp.model.Product;
import com.web.sb.SimpleWebApp.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService1 {
    //this class is going to use JPA repository to perform CRUD operations on the Product entity. It will use the ProductRepo interface to interact with the database.

    @Autowired
    ProductRepo productRepo;

   /* List<Product> products = new ArrayList<>( List.of(
            new Product(1, "Product 1", 10.0),
            new Product(2, "Product 2", 20.0),
            new Product(3, "Product 3", 30.0)
    ));*/
    // Logic to retrieve products from a database or any other source
    public List<Product> getProducts() {
        return productRepo.findAll();
    }

    public Product getProductById(int id) {

        return productRepo.findById(id).orElse(null); // or throw an exception if the product is not found
    }


    public void addProduct(Product product) {
        productRepo.save(product);
    }

    public void updateProduct(int id, Product product) {

        productRepo.save(product);
    }

    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }
}
